package com.giaphd.core.smb.framework.desensitize.core.slider.annotation;

import com.giaphd.core.smb.framework.desensitize.core.base.annotation.DesensitizeBy;
import com.giaphd.core.smb.framework.desensitize.core.slider.handler.IdCardDesensitization;
import com.fasterxml.jackson.annotation.JacksonAnnotationsInside;

import java.lang.annotation.*;

/** No description provided. */
@Documented
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@JacksonAnnotationsInside
@DesensitizeBy(handler = IdCardDesensitization.class)
public @interface IdCardDesensitize {

    /** prefix Keep method. */
    int prefixKeep() default 6;

    /** suffix Keep method. */
    int suffixKeep() default 2;

    /** replacer method. */
    String replacer() default "*";

    /** disable method. */
    String disable() default "";

}




