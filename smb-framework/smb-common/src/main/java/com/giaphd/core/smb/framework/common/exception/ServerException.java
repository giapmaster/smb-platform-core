package com.giaphd.core.smb.framework.common.exception;

import com.giaphd.core.smb.framework.common.exception.enums.GlobalErrorCodeConstants;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Internal server exception representing unexpected infrastructure failures.
 * Typically mapped to {@link GlobalErrorCodeConstants#INTERNAL_SERVER_ERROR}.
 */
@Data
@EqualsAndHashCode(callSuper = true)
public final class ServerException extends RuntimeException {

    /** Error code describing the failure. */
    private Integer code;
    /** Default message returned to the caller. */
    private String message;

    /**
     * Empty constructor for serialization frameworks.
     */
    public ServerException() {
    }

    public ServerException(ErrorCode errorCode) {
        this.code = errorCode.getCode();
        this.message = errorCode.getMsg();
    }

    public ServerException(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public Integer getCode() {
        return code;
    }

    public ServerException setCode(Integer code) {
        this.code = code;
        return this;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public ServerException setMessage(String message) {
        this.message = message;
        return this;
    }

}

