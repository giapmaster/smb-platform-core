package com.giaphd.core.smb.framework.datapermission.config;

import com.giaphd.core.smb.framework.datapermission.core.rpc.DataPermissionRequestInterceptor;
import com.giaphd.core.smb.framework.datapermission.core.rpc.DataPermissionRpcWebFilter;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;

import static com.giaphd.core.smb.framework.common.enums.WebFilterOrderEnum.TENANT_CONTEXT_FILTER;

/**
 * Auto-configuration for propagating data-permission context across RPC calls.
 */
@AutoConfiguration
@ConditionalOnClass(name = "feign.RequestInterceptor")
public class SmbDataPermissionRpcAutoConfiguration {

    @Bean
    public DataPermissionRequestInterceptor dataPermissionRequestInterceptor() {
        return new DataPermissionRequestInterceptor();
    }

    @Bean
    public FilterRegistrationBean<DataPermissionRpcWebFilter> dataPermissionRpcFilter() {
        FilterRegistrationBean<DataPermissionRpcWebFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new DataPermissionRpcWebFilter());
        registrationBean.setOrder(TENANT_CONTEXT_FILTER - 1); // Execute before tenant context filter.
        return registrationBean;
    }

}




