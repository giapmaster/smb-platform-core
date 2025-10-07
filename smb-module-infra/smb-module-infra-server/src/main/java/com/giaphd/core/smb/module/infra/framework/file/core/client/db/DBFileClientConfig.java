package com.giaphd.core.smb.module.infra.framework.file.core.client.db;

import com.giaphd.core.smb.module.infra.framework.file.core.client.FileClientConfig;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import org.hibernate.validator.constraints.URL;

/**
 * based on DB The configuration class of the stored file client
 *
 * @author Taro path source code
 */
@Data
public class DBFileClientConfig implements FileClientConfig {

    /**
     * Custom domain name
     */
    @NotEmpty(message = "domain Can't be empty")
    @URL(message = "domain Must be URL Format")
    private String domain;

}
