package com.giaphd.core.smb.module.infra.framework.file.core.client.ftp;

import com.giaphd.core.smb.module.infra.framework.file.core.client.FileClientConfig;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.URL;

/**
 * Ftp File client configuration class
 *
 * @author Taro path source code
 */
@Data
public class FtpFileClientConfig implements FileClientConfig {

    /**
     * Basic path
     */
    @NotEmpty(message = "Basic pathCan't be empty")
    private String basePath;

    /**
     * Custom domain name
     */
    @NotEmpty(message = "domain Can't be empty")
    @URL(message = "domain Must be URL Format")
    private String domain;

    /**
     * Host address
     */
    @NotEmpty(message = "host Can't be empty")
    private String host;
    /**
     * Host Port
     */
    @NotNull(message = "port Can't be empty")
    private Integer port;
    /**
     * username
     */
    @NotEmpty(message = "usernameCan't be empty")
    private String username;
    /**
     * password
     */
    @NotEmpty(message = "passwordCan't be empty")
    private String password;
    /**
     * Connection mode
     *
     * use {@link  cn.hutool.extra.ftp.FtpMode} Corresponding string
     */
    @NotEmpty(message = "Connection modeCan't be empty")
    private String mode;

}
