package com.giaphd.core.smb.module.system.enums.sms;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * SMS template type enumeration
 *
 * @author Taro path source code
 */
@Getter
@AllArgsConstructor
public enum SmsTemplateTypeEnum {

    VERIFICATION_CODE(1), // Verification code
    NOTICE(2), // notify
    PROMOTION(3), // marketing
    ;

    /**
     * type
     */
    private final int type;

}
