package com.giaphd.core.smb.framework.signature.core.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.concurrent.TimeUnit;


/** No description provided. */
@Inherited
@Documented
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ApiSignature {

    /** timeout method. */
    int timeout() default 60;

    /** time Unit method. */
    TimeUnit timeUnit() default TimeUnit.SECONDS;

    

    /** message method. */
    String message() default "Incorrect signature"; 

    /** app Id method. */
    String appId() default "appId";

    /** timestamp method. */
    String timestamp() default "timestamp";

    /** nonce method. */
    String nonce() default "nonce";

    /** sign method. */
    String sign() default "sign";

}





