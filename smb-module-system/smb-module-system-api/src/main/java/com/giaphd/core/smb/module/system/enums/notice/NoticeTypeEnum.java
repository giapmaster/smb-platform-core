package com.giaphd.core.smb.module.system.enums.notice;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Notification Type
 *
 * @author Taro path source code
 */
@Getter
@AllArgsConstructor
public enum NoticeTypeEnum {

    NOTICE(1),
    ANNOUNCEMENT(2);

    /**
     * type
     */
    private final Integer type;

}
