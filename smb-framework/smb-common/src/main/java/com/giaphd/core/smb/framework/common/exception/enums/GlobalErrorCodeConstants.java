package com.giaphd.core.smb.framework.common.exception.enums;

import com.giaphd.core.smb.framework.common.exception.ErrorCode;

/**
 * Global error codes shared across services.
 */
public interface GlobalErrorCodeConstants {

    ErrorCode SUCCESS = new ErrorCode(0, "OK");

    // Client side errors.
    ErrorCode BAD_REQUEST = new ErrorCode(400, "Invalid request parameters");
    ErrorCode UNAUTHORIZED = new ErrorCode(401, "Authentication required");
    ErrorCode FORBIDDEN = new ErrorCode(403, "Access denied");
    ErrorCode NOT_FOUND = new ErrorCode(404, "Resource not found");
    ErrorCode METHOD_NOT_ALLOWED = new ErrorCode(405, "HTTP method not allowed");
    ErrorCode LOCKED = new ErrorCode(423, "Resource is locked");
    ErrorCode TOO_MANY_REQUESTS = new ErrorCode(429, "Too many requests");

    // Server side errors.
    ErrorCode INTERNAL_SERVER_ERROR = new ErrorCode(500, "Internal server error");
    ErrorCode NOT_IMPLEMENTED = new ErrorCode(501, "Feature not implemented");
    ErrorCode ERROR_CONFIGURATION = new ErrorCode(502, "Configuration error");

    // Custom platform errors.
    ErrorCode REPEATED_REQUESTS = new ErrorCode(900, "Duplicate request");
    ErrorCode DEMO_DENY = new ErrorCode(901, "Operation disabled in demo environment");

    ErrorCode UNKNOWN = new ErrorCode(999, "Unknown error");

}

