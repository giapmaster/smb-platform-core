package com.giaphd.core.smb.framework.desensitize.core.regex.annotation;

import com.giaphd.core.smb.framework.desensitize.core.base.annotation.DesensitizeBy;
import com.giaphd.core.smb.framework.desensitize.core.regex.handler.DefaultRegexDesensitizationHandler;
import com.fasterxml.jackson.annotation.JacksonAnnotationsInside;

import java.lang.annotation.*;

/** No description provided. */
@Documented
@Target({ElementType.FIELD, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
@JacksonAnnotationsInside
@DesensitizeBy(handler = DefaultRegexDesensitizationHandler.class)
public @interface RegexDesensitize {

    /** regex method. */
    String regex() default "^[\\s\\S]*$";

    /** replacer method. */
    String replacer() default "******";

    /** disable method. */
    String disable() default "";

}




