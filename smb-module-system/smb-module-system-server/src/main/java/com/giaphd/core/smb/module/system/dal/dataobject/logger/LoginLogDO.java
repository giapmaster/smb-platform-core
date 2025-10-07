package com.giaphd.core.smb.module.system.dal.dataobject.logger;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.module.system.enums.logger.LoginLogTypeEnum;
import com.giaphd.core.smb.module.system.enums.logger.LoginResultEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * Login log table
 *
 * Note, including login and logout
 *
 * @author Taro path source code
 */
@TableName("system_login_log")
@KeySequence("system_login_log_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class LoginLogDO extends BaseDO {

    /**
     * Log primary key
     */
    private Long id;
    /**
     * Log Type
     *
     * enumerate {@link LoginLogTypeEnum}
     */
    private Integer logType;
    /**
     * Link Tracking Number
     */
    private String traceId;
    /**
     * User number
     */
    private Long userId;
    /**
     * User Type
     *
     * enumerate {@link UserTypeEnum}
     */
    private Integer userType;
    /**
     * User account
     *
     * Redundant, because the account can be changed
     */
    private String username;
    /**
     * Login results
     *
     * enumerate {@link LoginResultEnum}
     */
    private Integer result;
    /**
     * user IP
     */
    private String userIp;
    /**
     * Browser UA
     */
    private String userAgent;

}
