package com.giaphd.core.smb.module.system.dal.dataobject.permission;

import java.util.Set;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.tenant.core.db.TenantBaseDO;
import com.giaphd.core.smb.module.system.enums.permission.DataScopeEnum;
import com.giaphd.core.smb.module.system.enums.permission.RoleTypeEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Role DO
 *
 * @author ruoyi
 */
@TableName(value = "system_role", autoResultMap = true)
@KeySequence("system_role_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
public class RoleDO extends TenantBaseDO {

    /**
     * RoleID
     */
    @TableId
    private Long id;
    /**
     * Rolename
     */
    private String name;
    /**
     * RoleLogo
     *
     * enumerate
     */
    private String code;
    /**
     * RoleSort
     */
    private Integer sort;
    /**
     * Rolestate
     *
     * enumerate {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * Roletype
     *
     * enumerate {@link RoleTypeEnum}
     */
    private Integer type;
    /**
     * Remark
     */
    private String remark;

    /**
     * Data range
     *
     * enumerate {@link DataScopeEnum}
     */
    private Integer dataScope;
    /**
     * Data range(Specify the department array)
     *
     * suitableFor {@link #dataScope} The value of {@link DataScopeEnum#DEPT_CUSTOM} hour
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Set<Long> dataScopeDeptIds;

}
