package com.giaphd.core.smb.framework.common.exception.util;

import com.giaphd.core.smb.framework.common.exception.ErrorCode;
import com.giaphd.core.smb.framework.common.exception.ServiceException;
import com.giaphd.core.smb.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.google.common.annotations.VisibleForTesting;
import lombok.extern.slf4j.Slf4j;

/**
 * Helper methods for constructing {@link ServiceException} instances.
 */
@Slf4j
public class ServiceExceptionUtil {

    private ServiceExceptionUtil() {
    }

    public static ServiceException exception(ErrorCode errorCode) {
        return exception0(errorCode.getCode(), errorCode.getMsg());
    }

    public static ServiceException exception(ErrorCode errorCode, Object... params) {
        return exception0(errorCode.getCode(), errorCode.getMsg(), params);
    }

    public static ServiceException exception0(Integer code, String messagePattern, Object... params) {
        String message = doFormat(code, messagePattern, params);
        return new ServiceException(code, message);
    }

    public static ServiceException invalidParamException(String messagePattern, Object... params) {
        return exception0(GlobalErrorCodeConstants.BAD_REQUEST.getCode(), messagePattern, params);
    }

    /**
     * Format helper that mimics slf4j style message replacement.
     */
    @VisibleForTesting
    public static String doFormat(int code, String messagePattern, Object... params) {
        StringBuilder builder = new StringBuilder(messagePattern.length() + 50);
        int start = 0;
        int placeholderIndex;
        for (int i = 0; i < params.length; i++) {
            placeholderIndex = messagePattern.indexOf("{}", start);
            if (placeholderIndex == -1) {
                log.error("[doFormat][code={}, pattern={}, params={}] placeholder count does not match parameter count", code, messagePattern, params);
                if (start == 0) {
                    return messagePattern;
                }
                builder.append(messagePattern.substring(start));
                return builder.toString();
            }
            builder.append(messagePattern, start, placeholderIndex);
            builder.append(params[i]);
            start = placeholderIndex + 2;
        }
        if (messagePattern.indexOf("{}", start) != -1) {
            log.error("[doFormat][code={}, pattern={}, params={}] not all placeholders were replaced", code, messagePattern, params);
        }
        builder.append(messagePattern.substring(start));
        return builder.toString();
    }

}

