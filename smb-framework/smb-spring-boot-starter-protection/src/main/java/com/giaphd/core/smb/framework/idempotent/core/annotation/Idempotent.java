package com.giaphd.core.smb.framework.idempotent.core.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.concurrent.TimeUnit;

import com.giaphd.core.smb.framework.idempotent.core.keyresolver.IdempotentKeyResolver;
import com.giaphd.core.smb.framework.idempotent.core.keyresolver.impl.DefaultIdempotentKeyResolver;

/** No description provided. */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Idempotent {

    /** timeout method. */
    int timeout() default 1;
    /** time Unit method. */
    TimeUnit timeUnit() default TimeUnit.SECONDS;

    /** message method. */
    String message() default "Duplicated request, please try again later";

    /** key Resolver method. */
    Class<? extends IdempotentKeyResolver> keyResolver() default DefaultIdempotentKeyResolver.class;
    /** key Arg method. */
    String keyArg() default "";

    /** delete Key When Exception method. */
    boolean deleteKeyWhenException() default true;

}





