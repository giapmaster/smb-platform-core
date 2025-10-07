package com.giaphd.core.smb.framework.ratelimiter.core.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.concurrent.TimeUnit;

import com.giaphd.core.smb.framework.ratelimiter.core.keyresolver.RateLimiterKeyResolver;
import com.giaphd.core.smb.framework.ratelimiter.core.keyresolver.impl.DefaultRateLimiterKeyResolver;

/** No description provided. */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface RateLimiter {

    /** time method. */
    int time() default 1;
    /** time Unit method. */
    TimeUnit timeUnit() default TimeUnit.SECONDS;

    /** count method. */
    int count() default 100;

    /** message method. */
    String message() default ""; 

    /** key Resolver method. */
    Class<? extends RateLimiterKeyResolver> keyResolver() default DefaultRateLimiterKeyResolver.class;
    /** key Arg method. */
    String keyArg() default "";

}





