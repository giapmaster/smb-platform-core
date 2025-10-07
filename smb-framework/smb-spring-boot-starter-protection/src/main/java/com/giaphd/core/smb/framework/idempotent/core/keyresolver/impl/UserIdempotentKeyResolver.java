package com.giaphd.core.smb.framework.idempotent.core.keyresolver.impl;

import cn.hutool.crypto.SecureUtil;
import com.giaphd.core.smb.framework.common.util.string.StrUtils;
import com.giaphd.core.smb.framework.idempotent.core.annotation.Idempotent;
import com.giaphd.core.smb.framework.idempotent.core.keyresolver.IdempotentKeyResolver;
import com.giaphd.core.smb.framework.web.core.util.WebFrameworkUtils;
import org.aspectj.lang.JoinPoint;

/**
 * User-level idempotent key resolver,
 * assembling a key from the method name + method parameters + userId + userType.
 *
 * To reduce key length, MD5 compression is used.
 */
public class UserIdempotentKeyResolver implements IdempotentKeyResolver {

	@Override
	public String resolver(JoinPoint joinPoint, Idempotent idempotent) {
		String methodName = joinPoint.getSignature().toString();
		String argsStr = StrUtils.joinMethodArgs(joinPoint);
		Long userId = WebFrameworkUtils.getLoginUserId();
		Integer userType = WebFrameworkUtils.getLoginUserType();
		return SecureUtil.md5(methodName + argsStr + userId + userType);
	}

}
