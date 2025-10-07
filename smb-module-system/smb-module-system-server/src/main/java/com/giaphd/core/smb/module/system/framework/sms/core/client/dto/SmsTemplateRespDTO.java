package com.giaphd.core.smb.module.system.framework.sms.core.client.dto;

import com.giaphd.core.smb.module.system.framework.sms.core.enums.SmsTemplateAuditStatusEnum;

import lombok.Data;

/**
 * SMS template Response DTO
 *
 * @author Taro path source code
 */
@Data
public class SmsTemplateRespDTO {

    /**
     * Template number
     */
    private String id;
    /**
     * SMS content
     */
    private String content;
    /**
     * Review status
     *
     * enumerate {@link SmsTemplateAuditStatusEnum}
     */
    private Integer auditStatus;
    /**
     * Reasons for failure to pass the review
     */
    private String auditReason;

}
