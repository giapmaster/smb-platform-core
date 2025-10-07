package com.giaphd.core.smb.module.system.enums.permission;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Menu Type Enumeration Class
 *
 * @author Taro path source code
 */
@Getter
@AllArgsConstructor
public enum MenuTypeEnum {

    DIR(1), // Table of contents
    MENU(2), // menu
    BUTTON(3) // Button
    ;

    /**
     * type
     */
    private final Integer type;

}
