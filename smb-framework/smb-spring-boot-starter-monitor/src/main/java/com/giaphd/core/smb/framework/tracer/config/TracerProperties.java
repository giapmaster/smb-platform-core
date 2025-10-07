package com.giaphd.core.smb.framework.tracer.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Configuration properties for business tracing.
 */
@ConfigurationProperties("smb.tracer")
@Data
public class TracerProperties {
}
