package com.giaphd.core.smb.module.system.enums.sms;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Enumeration of SMS reception status
 *
 * @author Taro path source code
 * @date 2021/2/1 13:39
 */
@Getter
@AllArgsConstructor
public enum SmsReceiveStatusEnum {

    INIT(0), // initialization
    SUCCESS(10), // Received successfully
    FAILURE(20), // Receive failed
    ;

    private final int status;

}
