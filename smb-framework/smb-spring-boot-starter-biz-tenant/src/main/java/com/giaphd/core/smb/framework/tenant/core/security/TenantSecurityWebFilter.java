package com.giaphd.core.smb.framework.tenant.core.security;

import cn.hutool.core.collection.CollUtil;
import com.giaphd.core.smb.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.framework.common.util.servlet.ServletUtils;
import com.giaphd.core.smb.framework.security.core.LoginUser;
import com.giaphd.core.smb.framework.security.core.util.SecurityFrameworkUtils;
import com.giaphd.core.smb.framework.tenant.config.TenantProperties;
import com.giaphd.core.smb.framework.tenant.core.context.TenantContextHolder;
import com.giaphd.core.smb.framework.tenant.core.service.TenantFrameworkService;
import com.giaphd.core.smb.framework.web.config.WebProperties;
import com.giaphd.core.smb.framework.web.core.filter.ApiRequestFilter;
import com.giaphd.core.smb.framework.web.core.handler.GlobalExceptionHandler;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.AntPathMatcher;

import java.io.IOException;
import java.util.Objects;
import java.util.Set;

/**
 * Security filter that validates tenant access for each request.
 *
 * 1. Logged-in users must belong to the target tenant to avoid privilege escalation.
 * 2. Requests without a tenant id are only allowed when the URL is in the ignore list.
 * 3. Validates that the tenant exists and is enabled (not disabled or expired).
 */
@Slf4j
public class TenantSecurityWebFilter extends ApiRequestFilter {

    private final TenantProperties tenantProperties;

    /**
     * URLs that are allowed to bypass tenant checks.
     *
     * Resolves https://gitee.com/zhijiantianya/yudao-cloud/issues/ICUQL9 where configuration changes broke @TenantIgnore on controllers.
     */
    private final Set<String> ignoreUrls;

    private final AntPathMatcher pathMatcher;

    private final GlobalExceptionHandler globalExceptionHandler;
    private final TenantFrameworkService tenantFrameworkService;

    public TenantSecurityWebFilter(WebProperties webProperties,
                                   TenantProperties tenantProperties,
                                   Set<String> ignoreUrls,
                                   GlobalExceptionHandler globalExceptionHandler,
                                   TenantFrameworkService tenantFrameworkService) {
        super(webProperties);
        this.tenantProperties = tenantProperties;
        this.ignoreUrls = ignoreUrls;
        this.pathMatcher = new AntPathMatcher();
        this.globalExceptionHandler = globalExceptionHandler;
        this.tenantFrameworkService = tenantFrameworkService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        Long tenantId = TenantContextHolder.getTenantId();
        // 1. Verify that the logged-in user can access the target tenant.
        LoginUser user = SecurityFrameworkUtils.getLoginUser();
        if (user != null) {
            // If no tenant id is present, fall back to the user's tenant id.
            if (tenantId == null) {
                tenantId = user.getTenantId();
                TenantContextHolder.setTenantId(tenantId);
                // If a tenant id is provided, ensure it matches the user's tenant id to prevent privilege escalation.
            } else if (!Objects.equals(user.getTenantId(), TenantContextHolder.getTenantId())) {
                log.error("[doFilterInternal][Tenant({}) User({}/{}) attempted to access tenant({}) URL({}/{})]",
                        user.getTenantId(), user.getId(), user.getUserType(),
                        TenantContextHolder.getTenantId(), request.getRequestURI(), request.getMethod());
                ServletUtils.writeJSON(response, CommonResult.error(GlobalErrorCodeConstants.FORBIDDEN.getCode(),
                        "You do not have permission to access this tenant"));
                return;
            }
        }

        // For non-ignored URLs, validate the tenant identifier.
        if (!isIgnoreUrl(request)) {
            // 2. Reject requests without a tenant id.
            if (tenantId == null) {
                log.error("[doFilterInternal][URL({}/{}) missing tenant id]", request.getRequestURI(), request.getMethod());
                ServletUtils.writeJSON(response, CommonResult.error(GlobalErrorCodeConstants.BAD_REQUEST.getCode(),
                        "Tenant identifier is missing; please check the request"));
                return;
            }
            // 3. Validate tenant status (enabled, not expired, etc.).
            try {
                tenantFrameworkService.validTenant(tenantId);
            } catch (Throwable ex) {
                CommonResult<?> result = globalExceptionHandler.allExceptionHandler(request, ex);
                ServletUtils.writeJSON(response, result);
                return;
            }
        } else { // For ignored URLs, missing tenant id implies we skip tenant isolation to avoid errors.
            if (tenantId == null) {
                TenantContextHolder.setIgnore(true);
            }
        }

        // Continue with the filter chain.
        chain.doFilter(request, response);
    }

    private boolean isIgnoreUrl(HttpServletRequest request) {
        String apiUri = request.getRequestURI().substring(request.getContextPath().length());
        // Fast path match for performance.
        if (CollUtil.contains(tenantProperties.getIgnoreUrls(), apiUri)
                || CollUtil.contains(ignoreUrls, apiUri)) {
            return true;
        }
        // Fallback to Ant-style pattern matching.
        for (String url : tenantProperties.getIgnoreUrls()) {
            if (pathMatcher.match(url, apiUri)) {
                return true;
            }
        }
        for (String url : ignoreUrls) {
            if (pathMatcher.match(url, apiUri)) {
                return true;
            }
        }
        return false;
    }

}
