package com.giaphd.core.smb.framework.ratelimiter.core.keyresolver.impl;

import cn.hutool.crypto.SecureUtil;
import com.giaphd.core.smb.framework.common.util.servlet.ServletUtils;
import com.giaphd.core.smb.framework.common.util.string.StrUtils;
import com.giaphd.core.smb.framework.ratelimiter.core.annotation.RateLimiter;
import com.giaphd.core.smb.framework.ratelimiter.core.keyresolver.RateLimiterKeyResolver;
import org.aspectj.lang.JoinPoint;

/** Client Ip Rate Limiter Key Resolver. */
public class ClientIpRateLimiterKeyResolver implements RateLimiterKeyResolver {

    @Override
    public String resolver(JoinPoint joinPoint, RateLimiter rateLimiter) {
        String methodName = joinPoint.getSignature().toString();
        String argsStr = StrUtils.joinMethodArgs(joinPoint);
        String clientIp = ServletUtils.getClientIP();
        return SecureUtil.md5(methodName + argsStr + clientIp);
    }

}





