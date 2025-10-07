package com.giaphd.core.smb.module.system.dal.redis;

import com.giaphd.core.smb.module.system.dal.dataobject.oauth2.OAuth2AccessTokenDO;

/**
 * System Redis Key Enumeration class
 *
 * @author Taro path source code
 */
public interface RedisKeyConstants {

    /**
     * Cache of all sub-department numbers arrays of specified departments
     * <p>
     * KEY Format:dept_children_ids:{id}
     * VALUE Data type:String Sub-department number collection
     */
    String DEPT_CHILDREN_ID_LIST = "dept_children_ids";

    /**
     * Cache of roles
     * <p>
     * KEY Format:role:{id}
     * VALUE Data type:String Role information
     */
    String ROLE = "role";

    /**
     * Cache of user-owned role numbers
     * <p>
     * KEY Format:user_role_ids:{userId}
     * VALUE Data type:String Role number collection
     */
    String USER_ROLE_ID_LIST = "user_role_ids";

    /**
     * Cache with role number of specified menu
     * <p>
     * KEY Format:user_role_ids:{menuId}
     * VALUE Data type:String Role number collection
     */
    String MENU_ROLE_ID_LIST = "menu_role_ids";

    /**
     * Has the cache of menu number array corresponding to permissions
     * <p>
     * KEY Format:permission_menu_ids:{permission}
     * VALUE Data type:String Menu number array
     */
    String PERMISSION_MENU_ID_LIST = "permission_menu_ids";

    /**
     * OAuth2 Client cache
     * <p>
     * KEY Format:oauth_client:{id}
     * VALUE Data type:String Client information
     */
    String OAUTH_CLIENT = "oauth_client";

    /**
     * Access token cache
     * <p>
     * KEY Format:oauth2_access_token:{token}
     * VALUE Data type:String Access token information {@link OAuth2AccessTokenDO}
     * <p>
     * Due to dynamic expiration time, RedisTemplate operate
     */
    String OAUTH2_ACCESS_TOKEN = "oauth2_access_token:%s";

    /**
     * Cache of in-site message templates
     * <p>
     * KEY Format:notify_template:{code}
     * VALUE dataFormat:String Template information
     */
    String NOTIFY_TEMPLATE = "notify_template";

    /**
     * Email account cache
     * <p>
     * KEY Format:mail_account:{id}
     * VALUE dataFormat:String Account information
     */
    String MAIL_ACCOUNT = "mail_account";

    /**
     * Email template cache
     * <p>
     * KEY Format:mail_template:{code}
     * VALUE dataFormat:String Template information
     */
    String MAIL_TEMPLATE = "mail_template";

    /**
     * SMS template cache
     * <p>
     * KEY Format:sms_template:{id}
     * VALUE dataFormat:String Template information
     */
    String SMS_TEMPLATE = "sms_template";

    /**
     * Mini Program Subscription Template Cache
     *
     * KEY Format:wxa_subscribe_template:{userType}
     * VALUE Data format String, Template information
     */
    String WXA_SUBSCRIBE_TEMPLATE = "wxa_subscribe_template";

}
