package com.giaphd.core.smb.module.system.framework.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;

import com.giaphd.core.smb.framework.security.config.AuthorizeRequestsCustomizer;
import com.giaphd.core.smb.module.system.enums.ApiConstants;

/**
 * System Modular Security Configuration
 */
@Configuration(proxyBeanMethods = false, value = "systemSecurityConfiguration")
public class SecurityConfiguration {

    @Bean("systemAuthorizeRequestsCustomizer")
    public AuthorizeRequestsCustomizer authorizeRequestsCustomizer() {
        return new AuthorizeRequestsCustomizer() {

            @Override
            public void customize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry registry) {
                // TODO taro：thisindivualEachitemMeaningAllneedwantHeavycomplexConfiguration，Is there a common solution to be figured out
                // Swagger Interface Documentation
                registry.requestMatchers("/v3/api-docs/**").permitAll()
                        .requestMatchers("/webjars/**").permitAll()
                        .requestMatchers("/swagger-ui").permitAll()
                        .requestMatchers("/swagger-ui/**").permitAll();
                // Druid monitor
                registry.requestMatchers("/druid/**").permitAll();
                // Spring Boot Actuator ofinstallCompleteConfiguration
                registry.requestMatchers("/actuator").permitAll()
                        .requestMatchers("/actuator/**").permitAll();
                // RPC ClothesServiceofinstallCompleteConfiguration
                registry.requestMatchers(ApiConstants.PREFIX + "/**").permitAll();
            }

        };
    }

}
