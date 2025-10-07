package com.giaphd.core.smb.framework.swagger.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import jakarta.validation.constraints.NotEmpty;

/** No description provided. */
@ConfigurationProperties("smb.swagger")
@Data
public class SwaggerProperties {

    /**
     * 标题
     */
    @NotEmpty(message = "Title cannot be empty")
    private String title;
    /**
     * 描述
     */
    @NotEmpty(message = "Description cannot be empty")
    private String description;
    /**
     * 作者
     */
    @NotEmpty(message = "Author cannot be empty")
    private String author;
    /**
     * 版本
     */
    @NotEmpty(message = "Version cannot be empty")
    private String version;
    /**
     * url
     */
    @NotEmpty(message = "The scanned package cannot be empty")
    private String url;
    /**
     * email
     */
    @NotEmpty(message = "Scanned email cannot be empty")
    private String email;

    /**
     * license
     */
    @NotEmpty(message = "The scanned license cannot be empty")
    private String license;

    /**
     * license-url
     */
    @NotEmpty(message = "The scanned license-url cannot be empty")
    private String licenseUrl;

}
