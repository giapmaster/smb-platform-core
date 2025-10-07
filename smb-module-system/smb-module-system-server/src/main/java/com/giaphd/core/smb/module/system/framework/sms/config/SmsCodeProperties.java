package com.giaphd.core.smb.module.system.framework.sms.config;

import java.time.Duration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@ConfigurationProperties(prefix = "smb.sms-code")
@Validated
@Data
public class SmsCodeProperties {

    /**
     * Expiration time
     */
    @NotNull(message = "Expiration timeCan't be empty")
    private Duration expireTimes;
    /**
     * SMS sending frequency
     */
    @NotNull(message = "SMS sending frequencyCan't be empty")
    private Duration sendFrequency;
    /**
     * Maximum number of daily sends
     */
    @NotNull(message = "Maximum number of daily sendsCan't be empty")
    private Integer sendMaximumQuantityPerDay;
    /**
     * Minimum value of verification code
     */
    @NotNull(message = "Minimum value of verification codeCan't be empty")
    private Integer beginCode;
    /**
     * Maximum verification code value
     */
    @NotNull(message = "Maximum verification code valueCan't be empty")
    private Integer endCode;

}
