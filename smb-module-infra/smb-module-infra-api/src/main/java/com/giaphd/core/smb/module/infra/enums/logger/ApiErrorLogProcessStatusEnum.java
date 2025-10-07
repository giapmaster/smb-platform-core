package com.giaphd.core.smb.module.infra.enums.logger;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Processing status for API error data
 *
 */
@AllArgsConstructor
@Getter
public enum ApiErrorLogProcessStatusEnum {

    INIT(0, "Initial"),
    DONE(1, "Processed"),
    IGNORE(2, "Ignored");

    /**
     * Status
     */
    private final Integer status;
    /**
     * Resource type name
     */
    private final String name;

}
