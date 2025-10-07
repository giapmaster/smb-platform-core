package com.giaphd.core.smb.framework.common.exception;

import com.giaphd.core.smb.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.giaphd.core.smb.framework.common.exception.enums.ServiceErrorCodeRange;
import lombok.Data;

/**
 * Simple value object representing an error code and its default message.
 */
@Data
public class ErrorCode {

    /** Numeric code defined in {@link GlobalErrorCodeConstants} or module ranges. */
    private final Integer code;
    /** Default human readable message. */
    private final String msg;

    public ErrorCode(Integer code, String message) {
        this.code = code;
        this.msg = message;
    }

}

