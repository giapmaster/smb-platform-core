package com.giaphd.core.smb.framework.tenant.config;

import com.giaphd.core.smb.framework.tenant.core.rpc.TenantRequestInterceptor;
import com.giaphd.core.smb.framework.common.biz.system.tenant.TenantCommonApi;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@ConditionalOnProperty(prefix = "smb.tenant", value = "enable", matchIfMissing = true) // Allows disabling multi-tenancy via smb.tenant.enable=false
@EnableFeignClients(clients = TenantCommonApi.class) // Brings the related API services into the context
public class SmbTenantRpcAutoConfiguration {

    @Bean
    public TenantRequestInterceptor tenantRequestInterceptor() {
        return new TenantRequestInterceptor();
    }

}

