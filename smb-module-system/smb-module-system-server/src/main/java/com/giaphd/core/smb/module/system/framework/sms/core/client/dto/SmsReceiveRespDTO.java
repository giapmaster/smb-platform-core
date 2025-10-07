package com.giaphd.core.smb.module.system.framework.sms.core.client.dto;

import java.time.LocalDateTime;

import lombok.Data;

/**
 * Message reception Response DTO
 *
 * @author Taro path source code
 */
@Data
public class SmsReceiveRespDTO {

    /**
     * Whether the reception is successful
     */
    private Boolean success;
    /**
     * API The encoding of the received result
     */
    private String errorCode;
    /**
     * API Description of the received result
     */
    private String errorMsg;

    /**
     * Phone number
     */
    private String mobile;
    /**
     * User reception time
     */
    private LocalDateTime receiveTime;

    /**
     * Short message API Send the returned sequence number
     */
    private String serialNo;
    /**
     * Short messageLog number
     *
     * correspond SysSmsLogDO Number
     */
    private Long logId;

}
