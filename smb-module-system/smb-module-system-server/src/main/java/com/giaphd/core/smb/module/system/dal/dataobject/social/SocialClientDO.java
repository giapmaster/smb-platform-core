package com.giaphd.core.smb.module.system.dal.dataobject.social;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.tenant.core.db.TenantBaseDO;
import com.giaphd.core.smb.module.system.enums.social.SocialTypeEnum;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import me.zhyd.oauth.config.AuthConfig;

/**
 * Social Client DO
 *
 * correspond {@link AuthConfig} Configuration, meet different tenants, have their own client configuration, and realize social (three-party) login
 *
 * @author Taro path source code
 */
@TableName(value = "system_social_client", autoResultMap = true)
@KeySequence("system_social_client_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SocialClientDO extends TenantBaseDO {

    /**
     * Number, increase
     */
    @TableId
    private Long id;
    /**
     * Application name
     */
    private String name;
    /**
     * Social Type
     *
     * enumerate {@link SocialTypeEnum}
     */
    private Integer socialType;
    /**
     * User Type
     *
     * Purpose：NosameUser Type，correspondNosameofSmallProceduresequence，Need your own configuration
     *
     * enumerate {@link UserTypeEnum}
     */
    private Integer userType;
    /**
     * state
     *
     * enumerate {@link CommonStatusEnum}
     */
    private Integer status;

    /**
     * Client id
     */
    private String clientId;
    /**
     * Client Secret
     */
    private String clientSecret;

    /**
     * Agent number
     *
     * Currently only some“Social Type”In use:
     * 1. Enterprise WeChat：correspondAuthorizationsquareofnetPageansweruse ID
     */
    private String agentId;

}
