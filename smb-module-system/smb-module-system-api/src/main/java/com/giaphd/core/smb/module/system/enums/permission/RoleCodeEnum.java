package com.giaphd.core.smb.module.system.enums.permission;

import com.giaphd.core.smb.framework.common.util.object.ObjectUtils;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Role Identification Enumeration
 */
@Getter
@AllArgsConstructor
public enum RoleCodeEnum {

    SUPER_ADMIN("super_admin", "Super Administrator"),
    TENANT_ADMIN("tenant_admin", "Tenant Administrator"),
    CRM_ADMIN("crm_admin", "CRM administrator"); // CRM System-specific
    ;

    /**
     * Role encoding
     */
    private final String code;
    /**
     * name
     */
    private final String name;

    public static boolean isSuperAdmin(String code) {
        return ObjectUtils.equalsAny(code, SUPER_ADMIN.getCode());
    }

}
