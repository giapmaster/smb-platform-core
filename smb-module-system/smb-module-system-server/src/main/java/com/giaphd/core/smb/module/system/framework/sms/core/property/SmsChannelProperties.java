package com.giaphd.core.smb.module.system.framework.sms.core.property;

import org.springframework.validation.annotation.Validated;

import com.giaphd.core.smb.module.system.framework.sms.core.enums.SmsChannelEnum;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * SMS channel configuration category
 *
 * @author zzf
 * @since 2021/1/25 17:01
 */
@Data
@Validated
public class SmsChannelProperties {

    /**
     * Channel number
     */
    @NotNull(message = "SMS channel ID Can't be empty")
    private Long id;
    /**
     * SMS signature
     */
    @NotEmpty(message = "SMS signatureCan't be empty")
    private String signature;
    /**
     * Channel coding
     *
     * enumerate {@link SmsChannelEnum}
     */
    @NotEmpty(message = "Channel codingCan't be empty")
    private String code;
    /**
     * Short message API Account
     */
    @NotEmpty(message = "Short message API AccountCan't be empty")
    private String apiKey;
    /**
     * Short message API The key
     */
    @NotEmpty(message = "Short message API The keyCan't be empty")
    private String apiSecret;
    /**
     * Short messagesendBackAdjust URL
     */
    private String callbackUrl;

}
