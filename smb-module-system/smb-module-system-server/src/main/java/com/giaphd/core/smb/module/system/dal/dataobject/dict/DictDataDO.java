package com.giaphd.core.smb.module.system.dal.dataobject.dict;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Dictionary Data Table
 *
 * @author ruoyi
 */
@TableName("system_dict_data")
@KeySequence("system_dict_data_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@TenantIgnore
public class DictDataDO extends BaseDO {

    /**
     * Dictionary data number
     */
    @TableId
    private Long id;
    /**
     * Dictionary sorting
     */
    private Integer sort;
    /**
     * Dictionary tags
     */
    private String label;
    /**
     * Dictionary Value
     */
    private String value;
    /**
     * Dictionary Type
     *
     * redundancy {@link DictDataDO#getDictType()}
     */
    private String dictType;
    /**
     * state
     *
     * enumerate {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * Color Type
     *
     * Corresponding to element-ui for default、primary、success、info、warning、danger
     */
    private String colorType;
    /**
     * css style
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private String cssClass;
    /**
     * Remark
     */
    private String remark;

}
