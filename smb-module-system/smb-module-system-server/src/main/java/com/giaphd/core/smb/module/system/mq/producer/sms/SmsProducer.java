package com.giaphd.core.smb.module.system.mq.producer.sms;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import com.giaphd.core.smb.framework.common.core.KeyValue;
import com.giaphd.core.smb.module.system.mq.message.sms.SmsSendMessage;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;

/**
 * Sms SMS-related messages Producer
 *
 * @author zzf
 * @since 2021/3/9 16:35
 */
@Slf4j
@Component
public class SmsProducer {

    @Resource
    private ApplicationContext applicationContext;

    /**
     * send {@link SmsSendMessage} information
     *
     * @param logId SMS log number
     * @param mobile Phone number
     * @param channelId Channel number
     * @param apiTemplateId SMS template number
     * @param templateParams SMS template parameters
     */
    public void sendSmsSendMessage(Long logId, String mobile,
                                   Long channelId, String apiTemplateId, List<KeyValue<String, Object>> templateParams) {
        SmsSendMessage message = new SmsSendMessage().setLogId(logId).setMobile(mobile);
        message.setChannelId(channelId).setApiTemplateId(apiTemplateId).setTemplateParams(templateParams);
        applicationContext.publishEvent(message);
    }

}
