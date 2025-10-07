package com.giaphd.core.smb.framework.security.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.Collections;
import java.util.List;

@ConfigurationProperties(prefix = "smb.security")
@Validated
@Data
public class SecurityProperties {

    /** No description provided. */
    @NotEmpty(message = "Token Header Cannot be empty")
    private String tokenHeader = "Authorization";
    /** No description provided. */
    @NotEmpty(message = "Token Parameter Cannot be empty")
    private String tokenParameter = "token";

    /** No description provided. */
    @NotNull(message = "The mock mode switch cannot be empty")
    private Boolean mockEnable = false;
    /** No description provided. */
    @NotEmpty(message = "The key for mock mode cannot be empty") 
    private String mockSecret = "test";

    /** No description provided. */
    private List<String> permitAllUrls = Collections.emptyList();

    /** No description provided. */
    private Integer passwordEncoderLength = 4;
}





