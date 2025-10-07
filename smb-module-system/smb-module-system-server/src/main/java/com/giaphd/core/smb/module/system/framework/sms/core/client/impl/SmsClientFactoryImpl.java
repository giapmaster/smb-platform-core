package com.giaphd.core.smb.module.system.framework.sms.core.client.impl;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import org.springframework.util.Assert;
import org.springframework.validation.annotation.Validated;

import com.giaphd.core.smb.module.system.framework.sms.core.client.SmsClient;
import com.giaphd.core.smb.module.system.framework.sms.core.client.SmsClientFactory;
import com.giaphd.core.smb.module.system.framework.sms.core.enums.SmsChannelEnum;
import com.giaphd.core.smb.module.system.framework.sms.core.property.SmsChannelProperties;

import lombok.extern.slf4j.Slf4j;

/**
 * SMS client factory interface
 *
 * @author zzf
 */
@Validated
@Slf4j
public class SmsClientFactoryImpl implements SmsClientFactory {

    /**
     * SMS client Map
     * key: Channel number, use {@link SmsChannelProperties#getId()}
     */
    private final ConcurrentMap<Long, AbstractSmsClient> channelIdClients = new ConcurrentHashMap<>();

    /**
     * SMS client Map
     * key: Channel encoding, use {@link SmsChannelProperties#getCode()} ()}
     *
     * Note that in some scenarios, you need to obtain a certain channel type client, so you need to use it。
     * For example, parsing the SMS reception results is relatively common and does not require a certain channel number. {@link #channelIdClients}
     */
    private final ConcurrentMap<String, AbstractSmsClient> channelCodeClients = new ConcurrentHashMap<>();

    public SmsClientFactoryImpl() {
        // initialization channelCodeClients gather
        Arrays.stream(SmsChannelEnum.values()).forEach(channel -> {
            // Create an empty SmsChannelProperties Object
            SmsChannelProperties properties = new SmsChannelProperties().setCode(channel.getCode())
                    .setApiKey("default default").setApiSecret("default");
            // create Sms Client
            AbstractSmsClient smsClient = createSmsClient(properties);
            channelCodeClients.put(channel.getCode(), smsClient);
        });
    }

    @Override
    public SmsClient getSmsClient(Long channelId) {
        return channelIdClients.get(channelId);
    }

    @Override
    public SmsClient getSmsClient(String channelCode) {
        return channelCodeClients.get(channelCode);
    }

    @Override
    public SmsClient createOrUpdateSmsClient(SmsChannelProperties properties) {
        AbstractSmsClient client = channelIdClients.get(properties.getId());
        if (client == null) {
            client = this.createSmsClient(properties);
            client.init();
            channelIdClients.put(client.getId(), client);
        } else {
            client.refresh(properties);
        }
        return client;
    }

    private AbstractSmsClient createSmsClient(SmsChannelProperties properties) {
        SmsChannelEnum channelEnum = SmsChannelEnum.getByCode(properties.getCode());
        Assert.notNull(channelEnum, String.format("Channel Type(%s) Empty", channelEnum));
        // createClient
        switch (channelEnum) {
            case ALIYUN: return new AliyunSmsClient(properties);
            case DEBUG_DING_TALK: return new DebugDingTalkSmsClient(properties);
            case TENCENT: return new TencentSmsClient(properties);
            case HUAWEI: return  new HuaweiSmsClient(properties);
            case QINIU: return new QiniuSmsClient(properties);
        }
        // createfail，Error log + throw an exception
        log.error("[createSmsClient][Configuration({}) try to findNoarrivecombinesuitableofClientaccomplish]", properties);
        throw new IllegalArgumentException(String.format("Configuration(%s) try to findNoarrivecombinesuitableofClientaccomplish", properties));
    }

}
