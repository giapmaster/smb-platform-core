package com.giaphd.core.smb.module.infra.dal.dataobject.config;

import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.giaphd.core.smb.module.infra.enums.config.ConfigTypeEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * Parameter configuration table
 *
 * @author Taro path source code
 */
@TableName("infra_config")
@KeySequence("infra_config_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@TenantIgnore
public class ConfigDO extends BaseDO {

    /**
     * Parameter primary key
     */
    @TableId
    private Long id;
    /**
     * Parameter classification
     */
    private String category;
    /**
     * Parameter name
     */
    private String name;
    /**
     * Parameter key name
     *
     * More support DB Cannot be used directly when type key + @TableField("config_key") To implement the conversion, the reason "config_key" AS key There is an error
     */
    private String configKey;
    /**
     * Parameter key value
     */
    private String value;
    /**
     * Parameter Type
     *
     * enumerate {@link ConfigTypeEnum}
     */
    private Integer type;
    /**
     * Is it visible
     *
     * Invisible parameters are generally sensitive parameters and cannot be obtained at the front end.
     */
    private Boolean visible;
    /**
     * Remark
     */
    private String remark;

}
