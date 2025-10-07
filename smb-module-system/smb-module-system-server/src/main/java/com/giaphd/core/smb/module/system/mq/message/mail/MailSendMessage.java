package com.giaphd.core.smb.module.system.mq.message.mail;

import java.util.Collection;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * Send messages from email
 *
 * @author Taro path source code
 */
@Data
public class MailSendMessage {

    /**
     * Email log number
     */
    @NotNull(message = "Email log numberCan't be empty")
    private Long logId;
    /**
     * Receive email address
     */
    @NotEmpty(message = "Receive email addressCan't be empty")
    private Collection<String> toMails;
    /**
     * Cc email address
     */
    private Collection<String> ccMails;
    /**
     * Secure email address
     */
    private Collection<String> bccMails;
    /**
     * Email account number
     */
    @NotNull(message = "Email account numberCan't be empty")
    private Long accountId;

    /**
     * Email Sender
     */
    private String nickname;
    /**
     * Email Title
     */
    @NotEmpty(message = "Email TitleCan't be empty")
    private String title;
    /**
     * Email content
     */
    @NotEmpty(message = "Email contentCan't be empty")
    private String content;

}
