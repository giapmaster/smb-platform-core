package com.giaphd.core.smb.module.system.enums;

/**
 * System Operation log enumeration
 * Purpose: Unified management and also reduce Service Various“complex”String
 *
 * @author Taro path source code
 */
public interface LogRecordConstants {

    // ======================= SYSTEM_USER user =======================

    String SYSTEM_USER_TYPE = "SYSTEM user";
    String SYSTEM_USER_CREATE_SUB_TYPE = "createuser";
    String SYSTEM_USER_CREATE_SUCCESS = "createIt'suser【{{#user.nickname}}】";
    String SYSTEM_USER_UPDATE_SUB_TYPE = "renewuser";
    String SYSTEM_USER_UPDATE_SUCCESS = "renewIt'suser【{{#user.nickname}}】: {_DIFF{#updateReqVO}}";
    String SYSTEM_USER_DELETE_SUB_TYPE = "deleteuser";
    String SYSTEM_USER_DELETE_SUCCESS = "deleteIt'suser【{{#user.nickname}}】";
    String SYSTEM_USER_UPDATE_PASSWORD_SUB_TYPE = "Resetuserpassword";
    String SYSTEM_USER_UPDATE_PASSWORD_SUCCESS = "Willuser【{{#user.nickname}}】Password from【{{#user.password}}】Reset to【{{#newPassword}}】";

    // ======================= SYSTEM_ROLE Role =======================

    String SYSTEM_ROLE_TYPE = "SYSTEM Role";
    String SYSTEM_ROLE_CREATE_SUB_TYPE = "createRole";
    String SYSTEM_ROLE_CREATE_SUCCESS = "createIt'sRole【{{#role.name}}】";
    String SYSTEM_ROLE_UPDATE_SUB_TYPE = "renewRole";
    String SYSTEM_ROLE_UPDATE_SUCCESS = "renewIt'sRole【{{#role.name}}】: {_DIFF{#updateReqVO}}";
    String SYSTEM_ROLE_DELETE_SUB_TYPE = "deleteRole";
    String SYSTEM_ROLE_DELETE_SUCCESS = "deleteIt'sRole【{{#role.name}}】";

}
