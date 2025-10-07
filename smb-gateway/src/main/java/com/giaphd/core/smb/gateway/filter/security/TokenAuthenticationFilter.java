package com.giaphd.core.smb.gateway.filter.security;

import cn.hutool.core.util.StrUtil;
import com.giaphd.core.smb.framework.common.core.KeyValue;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.framework.common.util.date.LocalDateTimeUtils;
import com.giaphd.core.smb.framework.common.util.json.JsonUtils;
import com.giaphd.core.smb.gateway.util.SecurityFrameworkUtils;
import com.giaphd.core.smb.gateway.util.WebFrameworkUtils;
import com.giaphd.core.smb.framework.common.biz.system.oauth2.OAuth2TokenCommonApi;
import com.giaphd.core.smb.framework.common.biz.system.oauth2.dto.OAuth2AccessTokenCheckRespDTO;
import com.fasterxml.jackson.core.type.TypeReference;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import org.springframework.cloud.client.loadbalancer.reactive.ReactorLoadBalancerExchangeFilterFunction;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.Objects;
import java.util.function.Function;

import static com.giaphd.core.smb.framework.common.util.cache.CacheUtils.buildAsyncReloadingCache;

/**
 * Token filter: validates the token's validity
 * 1. When validation passes, forward userId, userType, tenantId to backend services via headers
 * 2. When validation fails, still forward the request to the backend; whether an endpoint requires login
 *    should be decided by the service itself
 *
 * @author SMB Framework
 */
@Component
public class TokenAuthenticationFilter implements GlobalFilter, Ordered {

    /**
     * The TypeReference corresponding to CommonResult<OAuth2AccessTokenCheckRespDTO>, used to parse checkToken results
     */
    private static final TypeReference<CommonResult<OAuth2AccessTokenCheckRespDTO>> CHECK_RESULT_TYPE_REFERENCE
            = new TypeReference<CommonResult<OAuth2AccessTokenCheckRespDTO>>() {};

    /**
     * An empty LoginUser result
     *
     * Used to solve the following issues:
     * 1. If {@link #getLoginUser(ServerWebExchange, String)} returns Mono.empty(), subsequent flatMap cannot proceed.
     * 2. When {@link #buildUser(String)} finds the token already expired, return LOGIN_USER_EMPTY to avoid cache refresh issues.
     */
    private static final LoginUser LOGIN_USER_EMPTY = new LoginUser();

    private final WebClient webClient;

    /**
     * Local cache for logged-in users
     *
     * key1: tenant id for multi-tenancy
     * key2: access token
     */
    private final LoadingCache<KeyValue<Long, String>, LoginUser> loginUserCache = buildAsyncReloadingCache(Duration.ofMinutes(1),
            new CacheLoader<KeyValue<Long, String>, LoginUser>() {

                @Override
                public LoginUser load(KeyValue<Long, String> token) {
                    String body = checkAccessToken(token.getKey(), token.getValue()).block();
                    return buildUser(body);
                }

            });

    public TokenAuthenticationFilter(ReactorLoadBalancerExchangeFilterFunction lbFunction) {
        // Q: Why not use OAuth2TokenApi to call the token check?
        // A1: Spring Cloud OpenFeign does not officially include Reactive support https://docs.spring.io/spring-cloud-openfeign/docs/current/reference/html/#reactive-support
        // A2: The token check API requires tenant-id passed in header, and we prefer not to implement a RequestInterceptor now
        // Therefore, use WebClient along with lbFunction to achieve load-balanced calls
        this.webClient = WebClient.builder().filter(lbFunction).build();
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        // Remove the login-user header to prevent header spoofing
        exchange = SecurityFrameworkUtils.removeLoginUser(exchange);

        // Case 1: No token, continue the filter chain directly
        String token = SecurityFrameworkUtils.obtainAuthorization(exchange);
        if (StrUtil.isEmpty(token)) {
            return chain.filter(exchange);
        }

        // Case 2: Token exists, resolve userId, userType, tenantId and forward them via headers to backend services
        // Important: defaultIfEmpty ensures that when Mono.empty() occurs, flatMap can still proceed with chain.filter(exchange),
        // avoiding returning an empty response to the client.
        ServerWebExchange finalExchange = exchange;
        return getLoginUser(exchange, token).defaultIfEmpty(LOGIN_USER_EMPTY).flatMap(user -> {
            // 1. No user, continue the filter chain
            if (user == LOGIN_USER_EMPTY || // the following expiresTime check is to handle tokens that are actually expired
                    user.getExpiresTime() == null || LocalDateTimeUtils.beforeNow(user.getExpiresTime())) {
                return chain.filter(finalExchange);
            }

            // 2.1 User exists, set login user
            SecurityFrameworkUtils.setLoginUser(finalExchange, user);
            // 2.2 Forward the user in the login-user header, stored as JSON
            ServerWebExchange newExchange = finalExchange.mutate()
                    .request(builder -> SecurityFrameworkUtils.setLoginUserHeader(builder, user)).build();
            return chain.filter(newExchange);
        });
    }

    private Mono<LoginUser> getLoginUser(ServerWebExchange exchange, String token) {
        // Get LoginUser from cache
        Long tenantId = WebFrameworkUtils.getTenantId(exchange);
        KeyValue<Long, String> cacheKey = new KeyValue<Long, String>().setKey(tenantId).setValue(token);
        LoginUser localUser = loginUserCache.getIfPresent(cacheKey);
        if (localUser != null) {
            return Mono.just(localUser);
        }

        // If cache miss, request remote service
        return checkAccessToken(tenantId, token).flatMap((Function<String, Mono<LoginUser>>) body -> {
            LoginUser remoteUser = buildUser(body);
            if (remoteUser != null) {
                // Cache non-null result
                loginUserCache.put(cacheKey, remoteUser);
                return Mono.just(remoteUser);
            }
            return Mono.empty();
        });
    }

    private Mono<String> checkAccessToken(Long tenantId, String token) {
        return webClient.get()
                .uri(OAuth2TokenCommonApi.URL_CHECK, uriBuilder -> uriBuilder.queryParam("accessToken", token).build())
                .headers(httpHeaders -> WebFrameworkUtils.setTenantIdHeader(tenantId, httpHeaders)) // Set tenant header
                .retrieve().bodyToMono(String.class);
    }

    private LoginUser buildUser(String body) {
        // Parse result; if invalid, return null
        CommonResult<OAuth2AccessTokenCheckRespDTO> result = JsonUtils.parseObject(body, CHECK_RESULT_TYPE_REFERENCE);
        if (result == null) {
            return null;
        }
        if (result.isError()) {
            // Special case: token expired (code = 401). Return LOGIN_USER_EMPTY to avoid cache treating the token as valid
            if (Objects.equals(result.getCode(), HttpStatus.UNAUTHORIZED.value())) {
                return LOGIN_USER_EMPTY;
            }
            return null;
        }

        // Build LoginUser
        OAuth2AccessTokenCheckRespDTO tokenInfo = result.getData();
        return new LoginUser().setId(tokenInfo.getUserId()).setUserType(tokenInfo.getUserType())
                .setInfo(tokenInfo.getUserInfo()) // Additional user information
                .setTenantId(tokenInfo.getTenantId()).setScopes(tokenInfo.getScopes())
                .setExpiresTime(tokenInfo.getExpiresTime());
    }

    @Override
    public int getOrder() {
        return -100; // Align order with Spring Security Filters
    }

}