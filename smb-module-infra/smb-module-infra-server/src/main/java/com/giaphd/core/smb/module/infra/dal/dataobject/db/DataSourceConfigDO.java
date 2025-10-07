package com.giaphd.core.smb.module.infra.dal.dataobject.db;

import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.mybatis.core.type.EncryptTypeHandler;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * Data source configuration
 *
 * @author Taro path source code
 */
@TableName(value = "infra_data_source_config", autoResultMap = true)
@KeySequence("infra_data_source_config_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@TenantIgnore
public class DataSourceConfigDO extends BaseDO {

    /**
     * Primary key number - Master Data Source
     */
    public static final Long ID_MASTER = 0L;

    /**
     * Primary key number
     */
    private Long id;
    /**
     * Connection name
     */
    private String name;

    /**
     * Data Sourceconnect
     */
    private String url;
    /**
     * username
     */
    private String username;
    /**
     * password
     */
    @TableField(typeHandler = EncryptTypeHandler.class)
    private String password;

}
