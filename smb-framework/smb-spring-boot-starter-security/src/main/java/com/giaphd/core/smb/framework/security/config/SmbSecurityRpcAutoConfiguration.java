package com.giaphd.core.smb.framework.security.config;

import com.giaphd.core.smb.framework.common.biz.system.permission.PermissionCommonApi;
import com.giaphd.core.smb.framework.security.core.rpc.LoginUserRequestInterceptor;
import com.giaphd.core.smb.framework.common.biz.system.oauth2.OAuth2TokenCommonApi;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

/** No description provided. */
@AutoConfiguration
@EnableFeignClients(clients = {OAuth2TokenCommonApi.class, 
        PermissionCommonApi.class})
public class SmbSecurityRpcAutoConfiguration {

    @Bean
    public LoginUserRequestInterceptor loginUserRequestInterceptor() {
        return new LoginUserRequestInterceptor();
    }

}





