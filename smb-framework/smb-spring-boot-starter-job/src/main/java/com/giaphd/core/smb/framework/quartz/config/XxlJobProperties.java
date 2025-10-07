package com.giaphd.core.smb.framework.quartz.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

/**
 * XXL-Job Configuration Class
 */
@ConfigurationProperties("xxl.job")
@Validated
@Data
public class XxlJobProperties {

    /**
     * Whether to enable, defaults to true to enable
     */
    private Boolean enabled = true;
    /**
     * Access token
     */
    private String accessToken;
    /**
     * Admin configuration
     */
    @NotNull(message = "Admin configuration cannot be empty")
    private AdminProperties admin;
    /**
     * Executor configuration
     */
    @NotNull(message = "Executor configuration cannot be empty")
    private ExecutorProperties executor;

    /**
     * XXL-Job Admin Configuration Properties
     */
    @Data
    @Valid
    public static class AdminProperties {

        /**
         * Admin addresses
         */
        @NotEmpty(message = "Scheduler address cannot be empty")
        private String addresses;

    }

    /**
     * XXL-Job Executor Configuration Properties
     */
    @Data
    @Valid
    public static class ExecutorProperties {

        /**
         * Default port
         *
         * Using -1 here means random port
         */
        private static final Integer PORT_DEFAULT = -1;

        /**
         * Default log retention days
         *
         * Set to -1 for permanent retention
         */
        private static final Integer LOG_RETENTION_DAYS_DEFAULT = 30;

        /**
         * Application name
         */
        @NotEmpty(message = "Application name cannot be empty")
        private String appName;
        /**
         * Executor IP
         */
        private String ip;
        /**
         * Executor Port
         */
        private Integer port = PORT_DEFAULT;
        /**
         * Log path
         */
        @NotEmpty(message = "Log path cannot be empty")
        private String logPath;
        /**
         * Log retention days
         */
        private Integer logRetentionDays = LOG_RETENTION_DAYS_DEFAULT;

    }

}
