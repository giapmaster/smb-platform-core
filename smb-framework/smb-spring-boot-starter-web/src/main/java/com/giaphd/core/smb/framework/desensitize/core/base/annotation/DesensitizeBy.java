package com.giaphd.core.smb.framework.desensitize.core.base.annotation;

import com.giaphd.core.smb.framework.desensitize.core.base.handler.DesensitizationHandler;
import com.giaphd.core.smb.framework.desensitize.core.base.serializer.StringDesensitizeSerializer;
import com.fasterxml.jackson.annotation.JacksonAnnotationsInside;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import java.lang.annotation.*;

/** No description provided. */
@Documented
@Target(ElementType.ANNOTATION_TYPE)
@Retention(RetentionPolicy.RUNTIME)
@JacksonAnnotationsInside 
@JsonSerialize(using = StringDesensitizeSerializer.class) 
public @interface DesensitizeBy {

    /** No description provided. */
    @SuppressWarnings("rawtypes")
    Class<? extends DesensitizationHandler> handler();

}




