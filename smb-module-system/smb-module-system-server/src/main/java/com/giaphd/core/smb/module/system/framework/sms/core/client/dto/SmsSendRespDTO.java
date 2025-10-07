package com.giaphd.core.smb.module.system.framework.sms.core.client.dto;

import lombok.Data;

/**
 * Send SMS Response DTO
 *
 * @author Taro path source code
 */
@Data
public class SmsSendRespDTO {

    /**
     * Successful
     */
    private Boolean success;

    /**
     * API Request number
     */
    private String apiRequestId;

    // ==================== Field on success ====================

    /**
     * Short message API Send the returned sequence number
     */
    private String serialNo;

    // ==================== Fields on failure ====================

    /**
     * API Return the error code
     *
     * Since the error code of a third party may be a string, use String type
     */
    private String apiCode;
    /**
     * API Return to the prompt
     */
    private String apiMsg;

}
