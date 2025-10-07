package com.giaphd.core.smb.framework.common.exception;

import com.giaphd.core.smb.framework.common.exception.enums.ServiceErrorCodeRange;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Business exception carrying an {@link ErrorCode} and message arguments.
 *
 * <p>Downstream callers should rely on {@link ServiceExceptionUtil} for construction
 * to ensure codes stay within {@link ServiceErrorCodeRange}.</p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
public final class ServiceException extends RuntimeException {

    /** Error code associated with the exception. */
    private Integer code;
    /** Localised error message. */
    private String message;

    /**
     * Empty constructor required for serialization frameworks.
     */
    public ServiceException() {
    }

    public ServiceException(ErrorCode errorCode) {
        this.code = errorCode.getCode();
        this.message = errorCode.getMsg();
    }

    public ServiceException(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public Integer getCode() {
        return code;
    }

    public ServiceException setCode(Integer code) {
        this.code = code;
        return this;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public ServiceException setMessage(String message) {
        this.message = message;
        return this;
    }

}

