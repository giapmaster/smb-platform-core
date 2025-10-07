package com.giaphd.core.smb.module.system.mq.producer.mail;

import java.util.Collection;

import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import com.giaphd.core.smb.module.system.mq.message.mail.MailSendMessage;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;

/**
 * Mail Email-related messages Producer
 *
 * @author wangjingyi
 * @since 2021/4/19 13:33
 */
@Slf4j
@Component
public class MailProducer {

    @Resource
    private ApplicationContext applicationContext;

    /**
     * send {@link MailSendMessage} information
     *
     * @param sendLogId senddayChroniclecoding
     * @param toMails   Receive email address
     * @param ccMails   Cc email address
     * @param bccMails  Secure email address
     * @param accountId Email account number
     * @param nickname  Email Sender
     * @param title     Email Title
     * @param content   Email content
     */
    public void sendMailSendMessage(Long sendLogId,
                                    Collection<String> toMails, Collection<String> ccMails, Collection<String> bccMails,
                                    Long accountId, String nickname, String title, String content) {
        MailSendMessage message = new MailSendMessage()
                .setLogId(sendLogId)
                .setToMails(toMails).setCcMails(ccMails).setBccMails(bccMails)
                .setAccountId(accountId).setNickname(nickname)
                .setTitle(title).setContent(content);
        applicationContext.publishEvent(message);
    }

}
