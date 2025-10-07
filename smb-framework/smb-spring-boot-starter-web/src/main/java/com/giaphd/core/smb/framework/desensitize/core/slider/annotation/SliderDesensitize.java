package com.giaphd.core.smb.framework.desensitize.core.slider.annotation;

import com.giaphd.core.smb.framework.desensitize.core.base.annotation.DesensitizeBy;
import com.giaphd.core.smb.framework.desensitize.core.slider.handler.DefaultDesensitizationHandler;
import com.fasterxml.jackson.annotation.JacksonAnnotationsInside;

import java.lang.annotation.*;

/** No description provided. */
@Documented
@Target({ElementType.FIELD, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
@JacksonAnnotationsInside
@DesensitizeBy(handler = DefaultDesensitizationHandler.class)
public @interface SliderDesensitize {

    /** suffix Keep method. */
    int suffixKeep() default 0;

    /** replacer method. */
    String replacer() default "*";

    /** prefix Keep method. */
    int prefixKeep() default 0;

    /** disable method. */
    String disable() default "";

}




