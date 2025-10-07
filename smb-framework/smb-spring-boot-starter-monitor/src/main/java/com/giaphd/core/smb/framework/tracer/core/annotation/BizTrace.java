package com.giaphd.core.smb.framework.tracer.core.annotation;

import java.lang.annotation.*;

/**
 * Marks a method so its business id and type are recorded in tracing spans.
 *
 * When enabling this annotation, update the SkyWalking OAP Server configuration (application.yaml) by
 * adding <code>biz.type</code> and <code>biz.id</code> to <code>SW_SEARCHABLE_TAG_KEYS</code>, then restart
 * the OAP server so the tags become searchable.
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
public @interface BizTrace {

    /** Tag key that stores the business identifier. */
    String ID_TAG = "biz.id";
    /** Tag key that stores the business type. */
    String TYPE_TAG = "biz.type";

    /**
     * @return custom operation name; defaults to declaringClass/method when empty
     */
    String operationName() default "";

    /**
     * @return expression that resolves to the business identifier
     */
    String id();

    /**
     * @return expression that resolves to the business type
     */
    String type();

}
