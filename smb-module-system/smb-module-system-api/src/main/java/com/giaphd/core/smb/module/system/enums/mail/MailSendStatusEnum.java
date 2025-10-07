package com.giaphd.core.smb.module.system.enums.mail;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Enumeration of sending status of emails
 *
 * @author wangjingyi
 * @since 2022/4/10 13:39
 */
@Getter
@AllArgsConstructor
public enum MailSendStatusEnum {

    INIT(0), // initialization
    SUCCESS(10), // Send successfully
    FAILURE(20), // Send failed
    IGNORE(30), // Ignore, that is, not sent
    ;

    private final int status;

}
