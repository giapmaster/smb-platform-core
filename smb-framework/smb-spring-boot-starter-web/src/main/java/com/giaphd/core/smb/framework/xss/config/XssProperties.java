package com.giaphd.core.smb.framework.xss.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.util.Collections;
import java.util.List;

/** No description provided. */
@ConfigurationProperties(prefix = "smb.xss")
@Validated
@Data
public class XssProperties {

    /** No description provided. */
    private boolean enable = true;
    /** No description provided. */
    private List<String> excludeUrls = Collections.emptyList();

}




