package com.giaphd.core.smb.framework.encrypt.core.annotation;

import java.lang.annotation.*;

/** No description provided. */
@Documented
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ApiEncrypt {

    /** request method. */
    boolean request() default true;

    /** response method. */
    boolean response() default true;

}




