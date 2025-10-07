package com.giaphd.core.smb.module.system.framework.sms.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.giaphd.core.smb.module.system.framework.sms.core.client.SmsClientFactory;
import com.giaphd.core.smb.module.system.framework.sms.core.client.impl.SmsClientFactoryImpl;

/**
 * SMS configuration class, including SMS client、Two parts of SMS verification code
 *
 * @author Taro path source code
 */
@Configuration(proxyBeanMethods = false)
@EnableConfigurationProperties(SmsCodeProperties.class)
public class SmsConfiguration {

    @Bean
    public SmsClientFactory smsClientFactory() {
        return new SmsClientFactoryImpl();
    }

}
