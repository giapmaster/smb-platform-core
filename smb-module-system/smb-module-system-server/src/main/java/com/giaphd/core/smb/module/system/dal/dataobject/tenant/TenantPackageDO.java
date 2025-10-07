package com.giaphd.core.smb.module.system.dal.dataobject.tenant;

import java.util.Set;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * Tenant package DO
 *
 * @author Taro path source code
 */
@TableName(value = "system_tenant_package", autoResultMap = true)
@KeySequence("system_tenant_package_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TenantIgnore
public class TenantPackageDO extends BaseDO {

    /**
     * Package number, self-added
     */
    private Long id;
    /**
     * Package name, unique
     */
    private String name;
    /**
     * Tenant packagestate
     *
     * enumerate {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * Remark
     */
    private String remark;
    /**
     * Associated menu number
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Set<Long> menuIds;

}
