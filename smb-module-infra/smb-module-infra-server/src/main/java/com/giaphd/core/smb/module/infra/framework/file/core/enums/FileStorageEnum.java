package com.giaphd.core.smb.module.infra.framework.file.core.enums;

import cn.hutool.core.util.ArrayUtil;
import com.giaphd.core.smb.module.infra.framework.file.core.client.FileClient;
import com.giaphd.core.smb.module.infra.framework.file.core.client.FileClientConfig;
import com.giaphd.core.smb.module.infra.framework.file.core.client.db.DBFileClient;
import com.giaphd.core.smb.module.infra.framework.file.core.client.db.DBFileClientConfig;
import com.giaphd.core.smb.module.infra.framework.file.core.client.ftp.FtpFileClient;
import com.giaphd.core.smb.module.infra.framework.file.core.client.ftp.FtpFileClientConfig;
import com.giaphd.core.smb.module.infra.framework.file.core.client.local.LocalFileClient;
import com.giaphd.core.smb.module.infra.framework.file.core.client.local.LocalFileClientConfig;
import com.giaphd.core.smb.module.infra.framework.file.core.client.s3.S3FileClient;
import com.giaphd.core.smb.module.infra.framework.file.core.client.s3.S3FileClientConfig;
import com.giaphd.core.smb.module.infra.framework.file.core.client.sftp.SftpFileClient;
import com.giaphd.core.smb.module.infra.framework.file.core.client.sftp.SftpFileClientConfig;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * File memory enumeration
 *
 * @author Taro path source code
 */
@AllArgsConstructor
@Getter
public enum FileStorageEnum {

    DB(1, DBFileClientConfig.class, DBFileClient.class),

    LOCAL(10, LocalFileClientConfig.class, LocalFileClient.class),
    FTP(11, FtpFileClientConfig.class, FtpFileClient.class),
    SFTP(12, SftpFileClientConfig.class, SftpFileClient.class),

    S3(20, S3FileClientConfig.class, S3FileClient.class),
    ;

    /**
     * Memory
     */
    private final Integer storage;

    /**
     * Configuration class
     */
    private final Class<? extends FileClientConfig> configClass;
    /**
     * Client class
     */
    private final Class<? extends FileClient> clientClass;

    public static FileStorageEnum getByStorage(Integer storage) {
        return ArrayUtil.firstMatch(o -> o.getStorage().equals(storage), values());
    }

}
