package com.giaphd.core.smb.framework.datapermission.core.annotation;

import com.giaphd.core.smb.framework.datapermission.core.rule.DataPermissionRule;

import java.lang.annotation.*;

/**
 * Declares that the target type or method should apply data-permission rules.
 * Multiple annotations can be combined; see {@link #includeRules()} / {@link #excludeRules()}.
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface DataPermission {

    /**
     * Enable or disable data-permission processing for the annotated element.
     * Useful when a class is annotated but a specific method should opt-out.
     */
    boolean enable() default true;

    /**
     * Additional rules that must be applied even if disabled globally.
     */
    Class<? extends DataPermissionRule>[] includeRules() default {};

    /**
     * Rules that should be skipped for the annotated element.
     */
    Class<? extends DataPermissionRule>[] excludeRules() default {};

}



