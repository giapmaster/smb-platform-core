package com.giaphd.core.smb.module.infra.framework.security.config;

import com.giaphd.core.smb.framework.security.config.AuthorizeRequestsCustomizer;
import com.giaphd.core.smb.module.infra.enums.ApiConstants;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;

/**
 * Infra Modular Security Configuration
 */
@Configuration(proxyBeanMethods = false, value = "infraSecurityConfiguration")
public class SecurityConfiguration {

    @Value("${spring.boot.admin.context-path:''}")
    private String adminSeverContextPath;

    @Bean("infraAuthorizeRequestsCustomizer")
    public AuthorizeRequestsCustomizer authorizeRequestsCustomizer() {
        return new AuthorizeRequestsCustomizer() {

            @Override
            public void customize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry registry) {
                // Swagger Interface Documentation
                registry.requestMatchers("/v3/api-docs/**").permitAll()
                        .requestMatchers("/webjars/**").permitAll()
                        .requestMatchers("/swagger-ui").permitAll()
                        .requestMatchers("/swagger-ui/**").permitAll();
                // Spring Boot Actuator çš„å®‰å…¨Configuration
                registry.requestMatchers("/actuator").permitAll()
                        .requestMatchers("/actuator/**").permitAll();
                // Druid monitor
                registry.requestMatchers("/druid/**").permitAll();
                // Spring Boot Admin Server çš„å®‰å…¨Configuration
                registry.requestMatchers(adminSeverContextPath).permitAll()
                        .requestMatchers(adminSeverContextPath + "/**").permitAll();
                // File reading
                registry.requestMatchers(buildAdminApi("/infra/file/*/get/**")).permitAll();

                // TODO èŠ‹è‰¿ï¼šè¿™ä¸ªæ¯ä¸ªé¡¹ç›®éƒ½éœ€è¦é‡å¤Configurationï¼Œå¾—æ‰æ‘¸æœ‰æ²¡é€šç”¨çš„æ–¹æ¡ˆ
                // RPC æœåŠ¡çš„å®‰å…¨Configuration
                registry.requestMatchers(ApiConstants.PREFIX + "/**").permitAll();
            }

        };
    }

}

