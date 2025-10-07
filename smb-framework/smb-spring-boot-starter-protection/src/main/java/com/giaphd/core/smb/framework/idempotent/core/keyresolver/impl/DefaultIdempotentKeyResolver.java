package com.giaphd.core.smb.framework.idempotent.core.keyresolver.impl;

import cn.hutool.crypto.SecureUtil;
import com.giaphd.core.smb.framework.common.util.string.StrUtils;
import com.giaphd.core.smb.framework.idempotent.core.annotation.Idempotent;
import com.giaphd.core.smb.framework.idempotent.core.keyresolver.IdempotentKeyResolver;
import org.aspectj.lang.JoinPoint;

/**
 * The default (global) idempotent key resolver uses the method name and method
 * parameters to assemble a key.
 * 
 * To prevent keys from being too long, MD5 is used for "compression."
 */
public class DefaultIdempotentKeyResolver implements IdempotentKeyResolver {

	@Override
	public String resolver(JoinPoint joinPoint, Idempotent idempotent) {
		String methodName = joinPoint.getSignature().toString();
		String argsStr = StrUtils.joinMethodArgs(joinPoint);
		return SecureUtil.md5(methodName + argsStr);
	}

}
