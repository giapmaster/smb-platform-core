package com.giaphd.core.smb.module.system.enums.sms;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * SMS sending status enumeration
 *
 * @author zzf
 * @date 2021/2/1 13:39
 */
@Getter
@AllArgsConstructor
public enum SmsSendStatusEnum {

    INIT(0), // initialization
    SUCCESS(10), // Send successfully
    FAILURE(20), // Send failed
    IGNORE(30), // Ignore, that is, not sent
    ;

    private final int status;

}
