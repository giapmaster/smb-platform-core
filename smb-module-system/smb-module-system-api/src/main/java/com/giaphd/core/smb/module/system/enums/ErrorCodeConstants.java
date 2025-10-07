package com.giaphd.core.smb.module.system.enums;

import com.giaphd.core.smb.framework.common.exception.ErrorCode;

/**
 * System Error code enumeration class
 *
 * system System, use 1-002-000-000 part
 */
public interface ErrorCodeConstants {

    // ========== AUTH Module 1-002-000-000 ==========
    ErrorCode AUTH_LOGIN_BAD_CREDENTIALS = new ErrorCode(1_002_000_000, "Login failed, account password is incorrect");
    ErrorCode AUTH_LOGIN_USER_DISABLED = new ErrorCode(1_002_000_001, "Login failed, account is disabled");
    ErrorCode AUTH_LOGIN_CAPTCHA_CODE_ERROR = new ErrorCode(1_002_000_004, "The verification code is incorrect, reason:{}");
    ErrorCode AUTH_THIRD_LOGIN_NOT_BIND = new ErrorCode(1_002_000_005, "Unbound account, need to be bound");
    ErrorCode AUTH_MOBILE_NOT_EXISTS = new ErrorCode(1_002_000_007, "The mobile phone number does not exist");
    ErrorCode AUTH_REGISTER_CAPTCHA_CODE_ERROR = new ErrorCode(1_002_000_008, "The verification code is incorrect, reason:{}");

    // ========== menuModule 1-002-001-000 ==========
    ErrorCode MENU_NAME_DUPLICATE = new ErrorCode(1_002_001_000, "The menu with that name already exists");
    ErrorCode MENU_PARENT_NOT_EXISTS = new ErrorCode(1_002_001_001, "The parent menu does not exist");
    ErrorCode MENU_PARENT_ERROR = new ErrorCode(1_002_001_002, "Can't set yourself as parent menu");
    ErrorCode MENU_NOT_EXISTS = new ErrorCode(1_002_001_003, "The menu does not exist");
    ErrorCode MENU_EXISTS_CHILDREN = new ErrorCode(1_002_001_004, "Submenu exists and cannot be deleted");
    ErrorCode MENU_PARENT_NOT_DIR_OR_MENU = new ErrorCode(1_002_001_005, "The parent menu must be a directory or menu");
    ErrorCode MENU_COMPONENT_NAME_DUPLICATE = new ErrorCode(1_002_001_006, "The menu with the component name already exists");

    // ========== RoleModule 1-002-002-000 ==========
    ErrorCode ROLE_NOT_EXISTS = new ErrorCode(1_002_002_000, "The character does not exist");
    ErrorCode ROLE_NAME_DUPLICATE = new ErrorCode(1_002_002_001, "Already exists called【{}】Role of");
    ErrorCode ROLE_CODE_DUPLICATE = new ErrorCode(1_002_002_002, "Already exists the【{}】Role of");
    ErrorCode ROLE_CAN_NOT_UPDATE_SYSTEM_TYPE_ROLE = new ErrorCode(1_002_002_003, "The type that cannot be operated is built-in systemRole of");
    ErrorCode ROLE_IS_DISABLE = new ErrorCode(1_002_002_004, "The name is【{}】Role ofHas been disabled");
    ErrorCode ROLE_ADMIN_CODE_ERROR = new ErrorCode(1_002_002_005, "Logo【{}】Cannot be used");

    // ========== userModule 1-002-003-000 ==========
    ErrorCode USER_USERNAME_EXISTS = new ErrorCode(1_002_003_000, "The user account already exists");
    ErrorCode USER_MOBILE_EXISTS = new ErrorCode(1_002_003_001, "The mobile phone number already exists");
    ErrorCode USER_EMAIL_EXISTS = new ErrorCode(1_002_003_002, "The email address already exists");
    ErrorCode USER_NOT_EXISTS = new ErrorCode(1_002_003_003, "The user does not exist");
    ErrorCode USER_IMPORT_LIST_IS_EMPTY = new ErrorCode(1_002_003_004, "Imported user data cannot be empty!");
    ErrorCode USER_PASSWORD_FAILED = new ErrorCode(1_002_003_005, "User password verification failed");
    ErrorCode USER_IS_DISABLE = new ErrorCode(1_002_003_006, "The name is【{}】The user has been disabled");
    ErrorCode USER_COUNT_MAX = new ErrorCode(1_002_003_008, "User creation failed because of: exceeded the tenant maximum tenant quota({})!");
    ErrorCode USER_IMPORT_INIT_PASSWORD = new ErrorCode(1_002_003_009, "The initial password cannot be empty");
    ErrorCode USER_MOBILE_NOT_EXISTS = new ErrorCode(1_002_003_010, "This mobile phone number has not been registered yet");
    ErrorCode USER_REGISTER_DISABLED = new ErrorCode(1_002_003_011, "Registration function is turned off");

    // ========== departmentModule 1-002-004-000 ==========
    ErrorCode DEPT_NAME_DUPLICATE = new ErrorCode(1_002_004_000, "The department that already exists");
    ErrorCode DEPT_PARENT_NOT_EXITS = new ErrorCode(1_002_004_001,"The parent department does not exist");
    ErrorCode DEPT_NOT_FOUND = new ErrorCode(1_002_004_002, "The current department does not exist");
    ErrorCode DEPT_EXITS_CHILDREN = new ErrorCode(1_002_004_003, "There is a sub-department and cannot be deleted");
    ErrorCode DEPT_PARENT_ERROR = new ErrorCode(1_002_004_004, "Can't set yourself as your parent department");
    ErrorCode DEPT_NOT_ENABLE = new ErrorCode(1_002_004_006, "department({})Not enabled, no selection is allowed");
    ErrorCode DEPT_PARENT_IS_CHILD = new ErrorCode(1_002_004_007, "Can't set up your own childdepartmentBe a fatherdepartment");

    // ========== postModule 1-002-005-000 ==========
    ErrorCode POST_NOT_FOUND = new ErrorCode(1_002_005_000, "The current position does not exist");
    ErrorCode POST_NOT_ENABLE = new ErrorCode(1_002_005_001, "post({}) Not enabled, no selection is allowed");
    ErrorCode POST_NAME_DUPLICATE = new ErrorCode(1_002_005_002, "The name already existspost");
    ErrorCode POST_CODE_DUPLICATE = new ErrorCode(1_002_005_003, "Already existsLogoofpost");

    // ========== Dictionary Type 1-002-006-000 ==========
    ErrorCode DICT_TYPE_NOT_EXISTS = new ErrorCode(1_002_006_001, "currentDictionary TypeDoes not exist");
    ErrorCode DICT_TYPE_NOT_ENABLE = new ErrorCode(1_002_006_002, "Dictionary TypeNot enabled, no selection is allowed");
    ErrorCode DICT_TYPE_NAME_DUPLICATE = new ErrorCode(1_002_006_003, "The name already existsDictionary Type");
    ErrorCode DICT_TYPE_TYPE_DUPLICATE = new ErrorCode(1_002_006_004, "Already existstypeofDictionary Type");
    ErrorCode DICT_TYPE_HAS_CHILDREN = new ErrorCode(1_002_006_005, "Cannot delete,Dictionary TypebesidesDictionary data");

    // ========== Dictionary data 1-002-007-000 ==========
    ErrorCode DICT_DATA_NOT_EXISTS = new ErrorCode(1_002_007_001, "currentDictionary dataDoes not exist");
    ErrorCode DICT_DATA_NOT_ENABLE = new ErrorCode(1_002_007_002, "Dictionary data({})Not enabled, no selection is allowed");
    ErrorCode DICT_DATA_VALUE_DUPLICATE = new ErrorCode(1_002_007_003, "Already existsvalueofDictionary data");

    // ========== Notices and Announcements 1-002-008-000 ==========
    ErrorCode NOTICE_NOT_FOUND = new ErrorCode(1_002_008_001, "currentNotices and AnnouncementsDoes not exist");

    // ========== SMS channel 1-002-011-000 ==========
    ErrorCode SMS_CHANNEL_NOT_EXISTS = new ErrorCode(1_002_011_000, "SMS channelDoes not exist");
    ErrorCode SMS_CHANNEL_DISABLE = new ErrorCode(1_002_011_001, "SMS channelNot enabled, no selection is allowed");
    ErrorCode SMS_CHANNEL_HAS_CHILDREN = new ErrorCode(1_002_011_002, "Cannot delete,SMS channelbesidesSMS template");

    // ========== SMS template 1-002-012-000 ==========
    ErrorCode SMS_TEMPLATE_NOT_EXISTS = new ErrorCode(1_002_012_000, "SMS templateDoes not exist");
    ErrorCode SMS_TEMPLATE_CODE_DUPLICATE = new ErrorCode(1_002_012_001, "Already coded as【{}】ofSMS template");
    ErrorCode SMS_TEMPLATE_API_ERROR = new ErrorCode(1_002_012_002, "Short message API The template call failed because:{}");
    ErrorCode SMS_TEMPLATE_API_AUDIT_CHECKING = new ErrorCode(1_002_012_003, "Short message API The template cannot be used, reason: Approval is under review");
    ErrorCode SMS_TEMPLATE_API_AUDIT_FAIL = new ErrorCode(1_002_012_004, "Short message API The template cannot be used, reason: the approval is not approved,{}");
    ErrorCode SMS_TEMPLATE_API_NOT_FOUND = new ErrorCode(1_002_012_005, "Short message API The template cannot be used, reason: The template does not exist");

    // ========== Short messagesend 1-002-013-000 ==========
    ErrorCode SMS_SEND_MOBILE_NOT_EXISTS = new ErrorCode(1_002_013_000, "The mobile phone number does not exist");
    ErrorCode SMS_SEND_MOBILE_TEMPLATE_PARAM_MISS = new ErrorCode(1_002_013_001, "Template parameters({})Missing");
    ErrorCode SMS_SEND_TEMPLATE_NOT_EXISTS = new ErrorCode(1_002_013_002, "SMS templateDoes not exist");

    // ========== Short messageVerification code 1-002-014-000 ==========
    ErrorCode SMS_CODE_NOT_FOUND = new ErrorCode(1_002_014_000, "The verification code does not exist");
    ErrorCode SMS_CODE_EXPIRED = new ErrorCode(1_002_014_001, "Verification code has expired");
    ErrorCode SMS_CODE_USED = new ErrorCode(1_002_014_002, "Verification code has been used");
    ErrorCode SMS_CODE_EXCEED_SEND_MAXIMUM_QUANTITY_PER_DAY = new ErrorCode(1_002_014_004, "More than every dayShort messagesendquantity");
    ErrorCode SMS_CODE_SEND_TOO_FAST = new ErrorCode(1_002_014_005, "Short messagesendToo frequent");

    // ========== Tenant information 1-002-015-000 ==========
    ErrorCode TENANT_NOT_EXISTS = new ErrorCode(1_002_015_000, "Tenant does not exist");
    ErrorCode TENANT_DISABLE = new ErrorCode(1_002_015_001, "The name is【{}】Tenants have been disabled");
    ErrorCode TENANT_EXPIRE = new ErrorCode(1_002_015_002, "The name is【{}】Tenants expired");
    ErrorCode TENANT_CAN_NOT_UPDATE_SYSTEM = new ErrorCode(1_002_015_003, "System tenants cannot modify、Delete and other operations!");
    ErrorCode TENANT_NAME_DUPLICATE = new ErrorCode(1_002_015_004, "The name is【{}】The tenant already exists");
    ErrorCode TENANT_WEBSITE_DUPLICATE = new ErrorCode(1_002_015_005, "The domain name is【{}】The tenant already exists");

    // ========== Tenant package 1-002-016-000 ==========
    ErrorCode TENANT_PACKAGE_NOT_EXISTS = new ErrorCode(1_002_016_000, "Tenant packageDoes not exist");
    ErrorCode TENANT_PACKAGE_USED = new ErrorCode(1_002_016_001, "The tenant is using this package. Please reset the package for the tenant before trying to delete it.");
    ErrorCode TENANT_PACKAGE_DISABLE = new ErrorCode(1_002_016_002, "The name is【{}】ofTenant packageHas been disabled");
    ErrorCode TENANT_PACKAGE_NAME_DUPLICATE = new ErrorCode(1_002_016_003, "The name already existsTenant package");

    // ========== Social users 1-002-018-000 ==========
    ErrorCode SOCIAL_USER_AUTH_FAILURE = new ErrorCode(1_002_018_000, "Social authorization failed because:{}");
    ErrorCode SOCIAL_USER_NOT_FOUND = new ErrorCode(1_002_018_001, "Social authorization failed and the corresponding user could not be found");

    ErrorCode SOCIAL_CLIENT_WEIXIN_MINI_APP_PHONE_CODE_ERROR = new ErrorCode(1_002_018_200, "Failed to obtain a mobile phone number");
    ErrorCode SOCIAL_CLIENT_WEIXIN_MINI_APP_QRCODE_ERROR = new ErrorCode(1_002_018_201, "Failed to obtain the mini program code");
    ErrorCode SOCIAL_CLIENT_WEIXIN_MINI_APP_SUBSCRIBE_TEMPLATE_ERROR = new ErrorCode(1_002_018_202, "Failed to obtain the mini program subscription message template");
    ErrorCode SOCIAL_CLIENT_WEIXIN_MINI_APP_SUBSCRIBE_MESSAGE_ERROR = new ErrorCode(1_002_018_203, "Failed to send a mini program subscription message");
    ErrorCode SOCIAL_CLIENT_WEIXIN_MINI_APP_ORDER_UPLOAD_SHIPPING_INFO_ERROR = new ErrorCode(1_002_018_204, "Failed to upload the WeChat mini program delivery information");
    ErrorCode SOCIAL_CLIENT_WEIXIN_MINI_APP_ORDER_NOTIFY_CONFIRM_RECEIVE_ERROR = new ErrorCode(1_002_018_205, "Uploading order receipt information of WeChat applet failed");
    ErrorCode SOCIAL_CLIENT_NOT_EXISTS = new ErrorCode(1_002_018_210, "The social client does not exist");
    ErrorCode SOCIAL_CLIENT_UNIQUE = new ErrorCode(1_002_018_211, "The social client already has configuration");

    // ========== OAuth2 Client 1-002-020-000 =========
    ErrorCode OAUTH2_CLIENT_NOT_EXISTS = new ErrorCode(1_002_020_000, "OAuth2 ClientDoes not exist");
    ErrorCode OAUTH2_CLIENT_EXISTS = new ErrorCode(1_002_020_001, "OAuth2 Clientserial numberAlready exists");
    ErrorCode OAUTH2_CLIENT_DISABLE = new ErrorCode(1_002_020_002, "OAuth2 ClientDisabled");
    ErrorCode OAUTH2_CLIENT_AUTHORIZED_GRANT_TYPE_NOT_EXISTS = new ErrorCode(1_002_020_003, "This authorization type is not supported");
    ErrorCode OAUTH2_CLIENT_SCOPE_OVER = new ErrorCode(1_002_020_004, "Excessive scope of authorization");
    ErrorCode OAUTH2_CLIENT_REDIRECT_URI_NOT_MATCH = new ErrorCode(1_002_020_005, "invalid redirect_uri: {}");
    ErrorCode OAUTH2_CLIENT_CLIENT_SECRET_ERROR = new ErrorCode(1_002_020_006, "invalid client_secret: {}");

    // ========== OAuth2 Authorization 1-002-021-000 =========
    ErrorCode OAUTH2_GRANT_CLIENT_ID_MISMATCH = new ErrorCode(1_002_021_000, "client_id Missing");
    ErrorCode OAUTH2_GRANT_REDIRECT_URI_MISMATCH = new ErrorCode(1_002_021_001, "redirect_uri Missing");
    ErrorCode OAUTH2_GRANT_STATE_MISMATCH = new ErrorCode(1_002_021_002, "state Missing");

    // ========== OAuth2 Authorization 1-002-022-000 =========
    ErrorCode OAUTH2_CODE_NOT_EXISTS = new ErrorCode(1_002_022_000, "code Does not exist");
    ErrorCode OAUTH2_CODE_EXPIRE = new ErrorCode(1_002_022_001, "code Expired");

    // ========== Email account 1-002-023-000 ==========
    ErrorCode MAIL_ACCOUNT_NOT_EXISTS = new ErrorCode(1_002_023_000, "Email accountDoes not exist");
    ErrorCode MAIL_ACCOUNT_RELATE_TEMPLATE_EXISTS = new ErrorCode(1_002_023_001, "Cannot delete,Email accountbesidesEmail Template");

    // ========== Email Template 1-002-024-000 ==========
    ErrorCode MAIL_TEMPLATE_NOT_EXISTS = new ErrorCode(1_002_024_000, "Email TemplateDoes not exist");
    ErrorCode MAIL_TEMPLATE_CODE_EXISTS = new ErrorCode(1_002_024_001, "Email Template code({}) Already exists");

    // ========== Email Send 1-002-025-000 ==========
    ErrorCode MAIL_SEND_TEMPLATE_PARAM_MISS = new ErrorCode(1_002_025_000, "Template parameters({})Missing");
    ErrorCode MAIL_SEND_MAIL_NOT_EXISTS = new ErrorCode(1_002_025_001, "MailDoes not exist");

    // ========== Site letter template 1-002-026-000 ==========
    ErrorCode NOTIFY_TEMPLATE_NOT_EXISTS = new ErrorCode(1_002_026_000, "Site letter templateDoes not exist");
    ErrorCode NOTIFY_TEMPLATE_CODE_DUPLICATE = new ErrorCode(1_002_026_001, "Already coded as【{}】Site letter template");

    // ========== Site letter template 1-002-027-000 ==========

    // ========== Send in-site messages 1-002-028-000 ==========
    ErrorCode NOTIFY_SEND_TEMPLATE_PARAM_MISS = new ErrorCode(1_002_028_000, "Template parameters({})Missing");

}
