package com.giaphd.core.smb.module.system.dal.dataobject.dept;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.module.system.dal.dataobject.user.AdminUserDO;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * User and job connection
 *
 * @author ruoyi
 */
@TableName("system_user_post")
@KeySequence("system_user_post_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
public class UserPostDO extends BaseDO {

    /**
     * Auto-increment primary key
     */
    @TableId
    private Long id;
    /**
     * user ID
     *
     * Related {@link AdminUserDO#getId()}
     */
    private Long userId;
    /**
     * Role ID
     *
     * Related {@link PostDO#getId()}
     */
    private Long postId;

}
