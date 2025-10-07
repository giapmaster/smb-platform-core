package com.giaphd.core.smb.module.infra.framework.file.core.client.local;

import com.giaphd.core.smb.module.infra.framework.file.core.client.FileClientConfig;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import org.hibernate.validator.constraints.URL;

/**
 * Configuration class of local file client
 *
 * @author Taro path source code
 */
@Data
public class LocalFileClientConfig implements FileClientConfig {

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

}
