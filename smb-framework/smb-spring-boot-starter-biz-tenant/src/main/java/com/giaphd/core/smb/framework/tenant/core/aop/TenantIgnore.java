package com.giaphd.core.smb.framework.tenant.core.aop;

import com.giaphd.core.smb.framework.tenant.config.TenantProperties;

import java.lang.annotation.*;

/**
 * Marks a method or type to skip automatic tenant filtering.
 *
 * Notes:
 * 1. Only the DB layer honours the annotation; Redis isolation is key based and MQ scenarios should add @TenantIgnore on consumers manually.
 * 2. When placed on a controller, the URL is added to {@link TenantProperties#getIgnoreUrls()}.
 * 3. When placed on a data object, the corresponding table is treated as part of {@link TenantProperties#getIgnoreTables()}.
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
public @interface TenantIgnore {

    /**
     * Whether tenant filtering is ignored; supports Spring EL expressions.
     */
    String enable() default "true";

}
