package com.giaphd.core.smb.module.system.mq.consumer.sms;

import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.giaphd.core.smb.module.system.mq.message.sms.SmsSendMessage;
import com.giaphd.core.smb.module.system.service.sms.SmsSendService;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;

/**
 * against {@link SmsSendMessage} Consumers
 *
 * @author zzf
 */
@Component
@Slf4j
public class SmsSendConsumer {

    @Resource
    private SmsSendService smsSendService;

    @EventListener
    @Async // Spring Event By default Producer The thread sent, through @Async Implement asynchronous
    public void onMessage(SmsSendMessage message) {
        log.info("[onMessage][Message content({})]", message);
        smsSendService.doSendSms(message);
    }

}
