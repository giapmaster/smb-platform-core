package com.giaphd.core.smb.module.system.enums.logger;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Type enumeration of login logs
 */
@Getter
@AllArgsConstructor
public enum LoginLogTypeEnum {

    LOGIN_USERNAME(100), // Log in with an account
    LOGIN_SOCIAL(101), // Use social login
    LOGIN_MOBILE(103), // Log in with your mobile phone
    LOGIN_SMS(104), // Log in with SMS

    LOGOUT_SELF(200),  // Log out on your own
    LOGOUT_DELETE(202), // Forced exit
    ;

    /**
     * Log Type
     */
    private final Integer type;

}
