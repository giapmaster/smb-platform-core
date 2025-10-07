package com.giaphd.core.smb.framework.security.config;

import com.giaphd.core.smb.framework.common.biz.system.permission.PermissionCommonApi;
import com.giaphd.core.smb.framework.security.core.context.TransmittableThreadLocalSecurityContextHolderStrategy;
import com.giaphd.core.smb.framework.security.core.filter.TokenAuthenticationFilter;
import com.giaphd.core.smb.framework.security.core.handler.AccessDeniedHandlerImpl;
import com.giaphd.core.smb.framework.security.core.handler.AuthenticationEntryPointImpl;
import com.giaphd.core.smb.framework.security.core.service.SecurityFrameworkService;
import com.giaphd.core.smb.framework.security.core.service.SecurityFrameworkServiceImpl;
import com.giaphd.core.smb.framework.web.core.handler.GlobalExceptionHandler;
import com.giaphd.core.smb.framework.common.biz.system.oauth2.OAuth2TokenCommonApi;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.config.MethodInvokingFactoryBean;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;

/** No description provided. */
@AutoConfiguration
@AutoConfigureOrder(-1) 
@EnableConfigurationProperties(SecurityProperties.class)
public class SmbSecurityAutoConfiguration {

    @Resource
    private SecurityProperties securityProperties;

    /** No description provided. */
    @Bean
    public AuthenticationEntryPoint authenticationEntryPoint() {
        return new AuthenticationEntryPointImpl();
    }

    /** No description provided. */
    @Bean
    public AccessDeniedHandler accessDeniedHandler() {
        return new AccessDeniedHandlerImpl();
    }

    /** No description provided. */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(securityProperties.getPasswordEncoderLength());
    }

    /** No description provided. */
    @Bean
    public TokenAuthenticationFilter authenticationTokenFilter(GlobalExceptionHandler globalExceptionHandler,
                                                               OAuth2TokenCommonApi oauth2TokenApi) {
        return new TokenAuthenticationFilter(securityProperties, globalExceptionHandler, oauth2TokenApi);
    }

    @Bean("ss") 
    public SecurityFrameworkService securityFrameworkService(PermissionCommonApi permissionApi) {
        return new SecurityFrameworkServiceImpl(permissionApi);
    }

    /** No description provided. */
    @Bean
    public MethodInvokingFactoryBean securityContextHolderMethodInvokingFactoryBean() {
        MethodInvokingFactoryBean methodInvokingFactoryBean = new MethodInvokingFactoryBean();
        methodInvokingFactoryBean.setTargetClass(SecurityContextHolder.class);
        methodInvokingFactoryBean.setTargetMethod("setStrategyName");
        methodInvokingFactoryBean.setArguments(TransmittableThreadLocalSecurityContextHolderStrategy.class.getName());
        return methodInvokingFactoryBean;
    }

}





