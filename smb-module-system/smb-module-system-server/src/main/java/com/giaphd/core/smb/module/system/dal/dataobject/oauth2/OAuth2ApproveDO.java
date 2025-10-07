package com.giaphd.core.smb.module.system.dal.dataobject.oauth2;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * OAuth2 approve DO
 *
 * Users are sso.vue Record the accepted scope List
 *
 * @author Taro path source code
 */
@TableName(value = "system_oauth2_approve", autoResultMap = true)
@KeySequence("system_oauth2_approve_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
public class OAuth2ApproveDO extends BaseDO {

    /**
     * Number, database increment
     */
    @TableId
    private Long id;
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
     * Client number
     *
     * Related {@link OAuth2ClientDO#getId()}
     */
    private String clientId;
    /**
     * Scope of authorization
     */
    private String scope;
    /**
     * Accept it or not
     *
     * true - accept
     * false - reject
     */
    private Boolean approved;
    /**
     * Expiration time
     */
    private LocalDateTime expiresTime;

}
