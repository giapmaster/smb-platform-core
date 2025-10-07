package com.giaphd.core.smb.module.infra.dal.dataobject.file;

import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * File table
 * Every time a file is uploaded, a record will be recorded in the table.
 *
 * @author Taro path source code
 */
@TableName("infra_file")
@KeySequence("infra_file_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class FileDO extends BaseDO {

    /**
     * Number, database increment
     */
    private Long id;
    /**
     * Configuration number
     *
     * Related {@link FileConfigDO#getId()}
     */
    private Long configId;
    /**
     * Original file name
     */
    private String name;
    /**
     * path, namely file name
     */
    private String path;
    /**
     * Access address
     */
    private String url;
    /**
     * Filed MIME Types, e.g. "application/octet-stream"
     */
    private String type;
    /**
     * File size
     */
    private Integer size;

}
