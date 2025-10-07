package com.giaphd.core.smb.framework.ratelimiter.core.keyresolver;

import com.giaphd.core.smb.framework.ratelimiter.core.annotation.RateLimiter;
import org.aspectj.lang.JoinPoint;

/** Rate Limiter Key Resolver. */
public interface RateLimiterKeyResolver {

    /** resolver method. */
    String resolver(JoinPoint joinPoint, RateLimiter rateLimiter);

}





