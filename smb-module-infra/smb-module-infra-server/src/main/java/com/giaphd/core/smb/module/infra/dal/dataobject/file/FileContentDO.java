package com.giaphd.core.smb.module.infra.dal.dataobject.file;

import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.giaphd.core.smb.module.infra.framework.file.core.client.db.DBFileClient;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * File content list
 *
 * Specially used for storage {@link DBFileClient} File content
 *
 * @author Taro path source code
 */
@TableName("infra_file_content")
@KeySequence("infra_file_content_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class FileContentDO extends BaseDO {

    /**
     * Number, database increment
     */
    @TableId
    private Long id;
    /**
     * Configuration number
     *
     * Related {@link FileConfigDO#getId()}
     */
    private Long configId;
    /**
     * path, namely file name
     */
    private String path;
    /**
     * File content
     */
    private byte[] content;

}
