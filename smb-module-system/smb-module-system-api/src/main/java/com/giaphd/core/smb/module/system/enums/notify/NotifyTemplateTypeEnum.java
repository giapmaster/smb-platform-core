package com.giaphd.core.smb.module.system.enums.notify;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Notification template type enumeration
 *
 * @author HUIHUI
 */
@Getter
@AllArgsConstructor
public enum NotifyTemplateTypeEnum {

    /**
     * System Message
     */
    SYSTEM_MESSAGE(2),
    /**
     * Notification message
     */
    NOTIFICATION_MESSAGE(1);

    private final Integer type;

}
