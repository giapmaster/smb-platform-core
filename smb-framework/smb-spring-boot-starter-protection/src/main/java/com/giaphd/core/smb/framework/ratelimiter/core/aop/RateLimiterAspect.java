package com.giaphd.core.smb.framework.ratelimiter.core.aop;

import cn.hutool.core.util.StrUtil;
import com.giaphd.core.smb.framework.common.exception.ServiceException;
import com.giaphd.core.smb.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.giaphd.core.smb.framework.common.util.collection.CollectionUtils;
import com.giaphd.core.smb.framework.ratelimiter.core.annotation.RateLimiter;
import com.giaphd.core.smb.framework.ratelimiter.core.keyresolver.RateLimiterKeyResolver;
import com.giaphd.core.smb.framework.ratelimiter.core.redis.RateLimiterRedisDAO;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.util.Assert;

import java.util.List;
import java.util.Map;

/** No description provided. */
@Aspect
@Slf4j
public class RateLimiterAspect {

    /** Key resolvers. */
    private final Map<Class<? extends RateLimiterKeyResolver>, RateLimiterKeyResolver> keyResolvers;

    private final RateLimiterRedisDAO rateLimiterRedisDAO;

    public RateLimiterAspect(List<RateLimiterKeyResolver> keyResolvers, RateLimiterRedisDAO rateLimiterRedisDAO) {
        this.keyResolvers = CollectionUtils.convertMap(keyResolvers, RateLimiterKeyResolver::getClass);
        this.rateLimiterRedisDAO = rateLimiterRedisDAO;
    }

    @Before("@annotation(rateLimiter)")
    public void beforePointCut(JoinPoint joinPoint, RateLimiter rateLimiter) {
        
        RateLimiterKeyResolver keyResolver = keyResolvers.get(rateLimiter.keyResolver());
        Assert.notNull(keyResolver, "The corresponding RateLimiterKeyResolver cannot be found");
        
        String key = keyResolver.resolver(joinPoint, rateLimiter);

        
        boolean success = rateLimiterRedisDAO.tryAcquire(key,
                rateLimiter.count(), rateLimiter.time(), rateLimiter.timeUnit());
        if (!success) {
            log.info("[beforePointCut][method({}) parameter({}) request to many request]", joinPoint.getSignature().toString(), joinPoint.getArgs());
            String message = StrUtil.blankToDefault(rateLimiter.message(),
                    GlobalErrorCodeConstants.TOO_MANY_REQUESTS.getMsg());
            throw new ServiceException(GlobalErrorCodeConstants.TOO_MANY_REQUESTS.getCode(), message);
        }
    }

}






