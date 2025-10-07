package com.giaphd.core.smb.module.infra.framework.file.config;

import com.giaphd.core.smb.module.infra.framework.file.core.client.FileClientFactory;
import com.giaphd.core.smb.module.infra.framework.file.core.client.FileClientFactoryImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * File configuration class
 *
 * @author Taro path source code
 */
@Configuration(proxyBeanMethods = false)
public class SmbFileAutoConfiguration {

    @Bean
    public FileClientFactory fileClientFactory() {
        return new FileClientFactoryImpl();
    }

}
