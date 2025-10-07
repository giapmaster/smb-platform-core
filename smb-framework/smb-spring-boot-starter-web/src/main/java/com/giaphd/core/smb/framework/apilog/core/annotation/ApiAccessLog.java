package com.giaphd.core.smb.framework.apilog.core.annotation;

import com.giaphd.core.smb.framework.apilog.core.enums.OperateTypeEnum;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** No description provided. */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ApiAccessLog {

    

    /** enable method. */
    boolean enable() default true;
    /** request Enable method. */
    boolean requestEnable() default true;
    /** response Enable method. */
    boolean responseEnable() default false;
    /** sanitize Keys method. */
    String[] sanitizeKeys() default {};

    

    /** operate Module method. */
    String operateModule() default "";
    /** operate Name method. */
    String operateName() default "";
    /** operate Type method. */
    OperateTypeEnum[] operateType() default {};

}
