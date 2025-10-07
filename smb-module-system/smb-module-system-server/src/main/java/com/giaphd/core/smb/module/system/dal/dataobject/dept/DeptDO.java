package com.giaphd.core.smb.module.system.dal.dataobject.dept;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.tenant.core.db.TenantBaseDO;
import com.giaphd.core.smb.module.system.dal.dataobject.user.AdminUserDO;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Department list
 *
 * @author ruoyi
 * @author Taro path source code
 */
@TableName("system_dept")
@KeySequence("system_dept_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
public class DeptDO extends TenantBaseDO {

    public static final Long PARENT_ID_ROOT = 0L;

    /**
     * departmentID
     */
    @TableId
    private Long id;
    /**
     * departmentname
     */
    private String name;
    /**
     * fatherdepartmentID
     *
     * Related {@link #id}
     */
    private Long parentId;
    /**
     * Display order
     */
    private Integer sort;
    /**
     * Person in charge
     *
     * Related {@link AdminUserDO#getId()}
     */
    private Long leaderUserId;
    /**
     * Contact number
     */
    private String phone;
    /**
     * Mail
     */
    private String email;
    /**
     * departmentstate
     *
     * enumerate {@link CommonStatusEnum}
     */
    private Integer status;

}
