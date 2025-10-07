package com.giaphd.core.smb.framework.idempotent.core.keyresolver;

import com.giaphd.core.smb.framework.idempotent.core.annotation.Idempotent;
import org.aspectj.lang.JoinPoint;

/** Idempotent Key Resolver. */
public interface IdempotentKeyResolver {

    /** resolver method. */
    String resolver(JoinPoint joinPoint, Idempotent idempotent);

}





