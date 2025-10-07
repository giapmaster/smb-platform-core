package com.giaphd.core.smb.module.system.dal.dataobject.tenant;

import java.time.LocalDateTime;
import java.util.List;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.mybatis.core.type.StringListTypeHandler;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.giaphd.core.smb.module.system.dal.dataobject.user.AdminUserDO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * Tenant DO
 *
 * @author Taro path source code
 */
@TableName(value = "system_tenant", autoResultMap = true)
@KeySequence("system_tenant_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TenantIgnore
public class TenantDO extends BaseDO {

    /**
     * Package number - system
     */
    public static final Long PACKAGE_ID_SYSTEM = 0L;

    /**
     * Tenantserial number，Self-increasing
     */
    private Long id;
    /**
     * Tenantname，only
     */
    private String name;
    /**
     * Contact user number
     *
     * Related {@link AdminUserDO#getId()}
     */
    private Long contactUserId;
    /**
     * Contact
     */
    private String contactName;
    /**
     * Contact your phone
     */
    private String contactMobile;
    /**
     * Tenantstate
     *
     * enumerate {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * Bind domain name list
     *
     * 1. Considering compatibility with WeChat applets, delivery is also allowed appid
     * 2. Why is an array, considering the management background、Member front desks have independent domain names or multiple management backends
     */
    @TableField(typeHandler = StringListTypeHandler.class)
    private List<String> websites;
    /**
     * TenantPackage number
     *
     * Related {@link TenantPackageDO#getId()}
     * Special logic：systemInsideSetTenant，No package，Temporary use {@link #PACKAGE_ID_SYSTEM} Logo
     */
    private Long packageId;
    /**
     * Expiration time
     */
    private LocalDateTime expireTime;
    /**
     * Number of accounts
     */
    private Integer accountCount;

}
