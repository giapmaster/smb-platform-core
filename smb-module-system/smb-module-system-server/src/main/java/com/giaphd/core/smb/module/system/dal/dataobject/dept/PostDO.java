package com.giaphd.core.smb.module.system.dal.dataobject.dept;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Job list
 *
 * @author ruoyi
 */
@TableName("system_post")
@KeySequence("system_post_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
public class PostDO extends BaseDO {

    /**
     * Job serial number
     */
    @TableId
    private Long id;
    /**
     * Job Name
     */
    private String name;
    /**
     * Job code
     */
    private String code;
    /**
     * Job sorting
     */
    private Integer sort;
    /**
     * state
     *
     * enumerate {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * Remark
     */
    private String remark;

}
