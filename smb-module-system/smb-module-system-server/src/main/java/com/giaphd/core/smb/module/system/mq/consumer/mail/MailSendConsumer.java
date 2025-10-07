package com.giaphd.core.smb.module.system.mq.consumer.mail;

import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.giaphd.core.smb.module.system.mq.message.mail.MailSendMessage;
import com.giaphd.core.smb.module.system.service.mail.MailSendService;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;

/**
 * against {@link MailSendMessage} Consumers
 *
 * @author Taro path source code
 */
@Component
@Slf4j
public class MailSendConsumer {

    @Resource
    private MailSendService mailSendService;

    @EventListener
    @Async // Spring Event By default Producer The thread sent, through @Async Implement asynchronous
    public void onMessage(MailSendMessage message) {
        log.info("[onMessage][Message content({})]", message);
        mailSendService.doSendMail(message);
    }

}
