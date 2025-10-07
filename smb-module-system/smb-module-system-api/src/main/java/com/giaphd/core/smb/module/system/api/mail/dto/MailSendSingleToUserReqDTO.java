package com.giaphd.core.smb.module.system.api.mail.dto;

import java.util.List;
import java.util.Map;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * Email Send Request DTO
 *
 * @author wangjingqi
 */
@Data
public class MailSendSingleToUserReqDTO {

    /**
     * User number
     *
     * If it is not empty, the corresponding user's mailbox will be loaded and added to {@link #toMails} middle
     */
    private Long userId;

    /**
     * Incoming email
     */
    private List<@Email String> toMails;
    /**
     * Cc email
     */
    private List<@Email String> ccMails;
    /**
     * Secure email address
     */
    private List<@Email String> bccMails;


    /**
     * Email template number
     */
    @NotNull(message = "Email template numberCan't be empty")
    private String templateCode;
    /**
     * Mail template parameters
     */
    private Map<String, Object> templateParams;

}
