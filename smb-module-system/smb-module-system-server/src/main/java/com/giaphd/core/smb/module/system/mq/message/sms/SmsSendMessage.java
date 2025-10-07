package com.giaphd.core.smb.module.system.mq.message.sms;

import java.util.List;

import com.giaphd.core.smb.framework.common.core.KeyValue;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * Send message
 *
 * @author Taro path source code
 */
@Data
public class SmsSendMessage {

    /**
     * SMS log number
     */
    @NotNull(message = "SMS log numberCan't be empty")
    private Long logId;
    /**
     * Phone number
     */
    @NotNull(message = "Phone numberCan't be empty")
    private String mobile;
    /**
     * SMS channel number
     */
    @NotNull(message = "SMS channel numberCan't be empty")
    private Long channelId;
    /**
     * Short message API Template number
     */
    @NotNull(message = "Short message API Template numberCan't be empty")
    private String apiTemplateId;
    /**
     * Short messageTemplate parameters
     */
    private List<KeyValue<String, Object>> templateParams;

}
