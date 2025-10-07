package com.giaphd.core.smb.framework.banner.config;

import com.giaphd.core.smb.framework.banner.core.BannerApplicationRunner;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

/** No description provided. */
@AutoConfiguration
public class SmbBannerAutoConfiguration {

    @Bean
    public BannerApplicationRunner bannerApplicationRunner() {
        return new BannerApplicationRunner();
    }

}





