package com.giaphd.core.smb.framework.ratelimiter.core.keyresolver.impl;

import cn.hutool.crypto.SecureUtil;
import com.giaphd.core.smb.framework.common.util.string.StrUtils;
import com.giaphd.core.smb.framework.ratelimiter.core.annotation.RateLimiter;
import com.giaphd.core.smb.framework.ratelimiter.core.keyresolver.RateLimiterKeyResolver;
import com.giaphd.core.smb.framework.web.core.util.WebFrameworkUtils;
import org.aspectj.lang.JoinPoint;

/** User Rate Limiter Key Resolver. */
public class UserRateLimiterKeyResolver implements RateLimiterKeyResolver {

    @Override
    public String resolver(JoinPoint joinPoint, RateLimiter rateLimiter) {
        String methodName = joinPoint.getSignature().toString();
        String argsStr = StrUtils.joinMethodArgs(joinPoint);
        Long userId = WebFrameworkUtils.getLoginUserId();
        Integer userType = WebFrameworkUtils.getLoginUserType();
        return SecureUtil.md5(methodName + argsStr + userId + userType);
    }

}





