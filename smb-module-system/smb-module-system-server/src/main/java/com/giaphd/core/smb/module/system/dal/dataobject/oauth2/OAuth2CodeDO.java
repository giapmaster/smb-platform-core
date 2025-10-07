package com.giaphd.core.smb.module.system.dal.dataobject.oauth2;

import java.time.LocalDateTime;
import java.util.List;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * OAuth2 Authorization code DO
 *
 * @author Taro path source code
 */
@TableName(value = "system_oauth2_code", autoResultMap = true)
@KeySequence("system_oauth2_code_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
public class OAuth2CodeDO extends BaseDO {

    /**
     * Numbering, database increment
     */
    private Long id;
    /**
     * Authorization code
     */
    private String code;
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
     * Related {@link OAuth2ClientDO#getClientId()}
     */
    private String clientId;
    /**
     * Scope of authorization
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> scopes;
    /**
     * Redirect address
     */
    private String redirectUri;
    /**
     * state
     */
    private String state;
    /**
     * Expiration time
     */
    private LocalDateTime expiresTime;

}
