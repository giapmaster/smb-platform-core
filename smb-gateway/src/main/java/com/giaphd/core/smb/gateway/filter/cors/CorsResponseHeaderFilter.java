package com.giaphd.core.smb.gateway.filter.cors;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.NettyWriteResponseFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Fixes the Spring Cloud Gateway 2.x issue where the response headers contain duplicate
 * CORS entries such as {@code Access-Control-Allow-Origin}.
 *
 * See https://blog.csdn.net/zimou5581/article/details/90043178 for the original analysis.
 *
 * This class mirrors the legacy Yudao implementation exactly; only the package name and
 * comment language were adjusted.
 *
 * @author Yudao Source
 */
@Component
public class CorsResponseHeaderFilter implements GlobalFilter, Ordered {

    @Override
    public int getOrder() {
        // Execute immediately after NettyWriteResponseFilter so we can post-process headers.
        // Must be ordered later to ensure we run after the response is written back.
        return NettyWriteResponseFilter.WRITE_RESPONSE_FILTER_ORDER + 1;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        return chain.filter(exchange).then(Mono.defer(() -> {
            // https://gitee.com/zhijiantianya/yudao-cloud/pulls/177/
            List<String> keysToModify = exchange.getResponse().getHeaders().entrySet().stream()
                    .filter(kv -> kv.getValue() != null && kv.getValue().size() > 1)
                    .filter(kv -> kv.getKey().equals(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN)
                            || kv.getKey().equals(HttpHeaders.ACCESS_CONTROL_ALLOW_CREDENTIALS))
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());
            keysToModify.forEach(key -> {
                List<String> values = exchange.getResponse().getHeaders().get(key);
                if (values != null && !values.isEmpty()) {
                    exchange.getResponse().getHeaders().put(key, Collections.singletonList(values.get(0)));
                }
            });
            return chain.filter(exchange);
        }));
    }

}


