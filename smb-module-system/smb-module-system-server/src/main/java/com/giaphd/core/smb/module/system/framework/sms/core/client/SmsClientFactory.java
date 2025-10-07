package com.giaphd.core.smb.module.system.framework.sms.core.client;

import com.giaphd.core.smb.module.system.framework.sms.core.property.SmsChannelProperties;

/**
 * Factory interface of SMS client
 *
 * @author zzf
 * @since 2021/1/28 14:01
 */
public interface SmsClientFactory {

    /**
     * Get text messages Client
     *
     * @param channelId Channel number
     * @return Short message Client
     */
    SmsClient getSmsClient(Long channelId);

    /**
     * Get text messages Client
     *
     * @param channelCode Channel coding
     * @return Short message Client
     */
    SmsClient getSmsClient(String channelCode);

    /**
     * createShort message Client
     *
     * @param properties Configuration Objects
     * @return Short message Client
     */
    SmsClient createOrUpdateSmsClient(SmsChannelProperties properties);

}
