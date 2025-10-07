package com.giaphd.core.smb.framework.redis.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

/** No description provided. */
@ConfigurationProperties("smb.cache")
@Data
@Validated
public class SmbCacheProperties {

    /** No description provided. */
    private static final Integer REDIS_SCAN_BATCH_SIZE_DEFAULT = 30;

    /** No description provided. */
    private Integer redisScanBatchSize = REDIS_SCAN_BATCH_SIZE_DEFAULT;

}






