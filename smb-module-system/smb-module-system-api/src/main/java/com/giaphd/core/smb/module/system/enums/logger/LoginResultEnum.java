package com.giaphd.core.smb.module.system.enums.logger;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Enumeration class for login results
 */
@Getter
@AllArgsConstructor
public enum LoginResultEnum {

    SUCCESS(0), // success
    BAD_CREDENTIALS(10), // Incorrect account or password
    USER_DISABLED(20), // User is disabled
    CAPTCHA_NOT_FOUND(30), // The image verification code does not exist
    CAPTCHA_CODE_ERROR(31), // The image verification code is incorrect

    ;

    /**
     * result
     */
    private final Integer result;

}
