package com.giaphd.core.smb.module.system.dal.dataobject.oauth2;

import java.util.List;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.giaphd.core.smb.module.system.enums.oauth2.OAuth2GrantTypeEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * OAuth2 Client DO
 *
 * @author Taro path source code
 */
@TableName(value = "system_oauth2_client", autoResultMap = true)
@KeySequence("system_oauth2_client_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@TenantIgnore
public class OAuth2ClientDO extends BaseDO {

    /**
     * Number, database increment
     *
     * because SQL Server In storage String There is a problem with the primary key, so use it temporarily Long type
     */
    @TableId
    private Long id;
    /**
     * Clientserial number
     */
    private String clientId;
    /**
     * ClientKey
     */
    private String secret;
    /**
     * Application name
     */
    private String name;
    /**
     * Application icon
     */
    private String logo;
    /**
     * Application Description
     */
    private String description;
    /**
     * state
     *
     * enumerate {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * The validity period of the access token
     */
    private Integer accessTokenValiditySeconds;
    /**
     * The validity period of the refresh token
     */
    private Integer refreshTokenValiditySeconds;
    /**
     * Redirectable URI address
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> redirectUris;
    /**
     * Authorizationtype（model）
     *
     * enumerate {@link OAuth2GrantTypeEnum}
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> authorizedGrantTypes;
    /**
     * Scope of authorization
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> scopes;
    /**
     * Automatic authorization Scope
     *
     * code When authorized, if scope Within this range, it will be automatically passed
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> autoApproveScopes;
    /**
     * Permissions
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> authorities;
    /**
     * resource
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> resourceIds;
    /**
     * Additional Information,JSON Format
     */
    private String additionalInformation;

}
