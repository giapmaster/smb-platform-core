package com.giaphd.core.smb.module.system.enums.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Enumeration values ​​of gender
 *
 * @author Taro path source code
 */
@Getter
@AllArgsConstructor
public enum SexEnum {

    /** male */
    MALE(1),
    /** female */
    FEMALE(2),
    /* unknown */
    UNKNOWN(0);

    /**
     * gender
     */
    private final Integer sex;

}
