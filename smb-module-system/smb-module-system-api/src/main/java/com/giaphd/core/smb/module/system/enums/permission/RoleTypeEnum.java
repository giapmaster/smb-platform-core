package com.giaphd.core.smb.module.system.enums.permission;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RoleTypeEnum {

    /**
     * Built-in roles
     */
    SYSTEM(1),
    /**
     * Custom roles
     */
    CUSTOM(2);

    private final Integer type;

}
