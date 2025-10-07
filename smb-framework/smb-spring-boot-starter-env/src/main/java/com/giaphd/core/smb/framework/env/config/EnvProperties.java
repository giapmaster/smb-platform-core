package com.giaphd.core.smb.framework.env.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Environment configuration properties.
 */
@ConfigurationProperties(prefix = "smb.env")
@Data
public class EnvProperties {

    public static final String TAG_KEY = "smb.env.tag";

    /**
     * Environment tag.
     */
    private String tag;

}
