package com.giaphd.core.smb.framework.datapermission.config;

import java.util.List;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Bean;

import com.giaphd.core.smb.framework.common.biz.system.permission.PermissionCommonApi;
import com.giaphd.core.smb.framework.datapermission.core.rule.dept.DeptDataPermissionRule;
import com.giaphd.core.smb.framework.datapermission.core.rule.dept.DeptDataPermissionRuleCustomizer;
import com.giaphd.core.smb.framework.security.core.LoginUser;

import cn.hutool.extra.spring.SpringUtil;

/**
 * Auto-configuration that registers the department data-permission rule.
 */
@AutoConfiguration
@ConditionalOnClass(LoginUser.class)
@ConditionalOnBean(value = {DeptDataPermissionRuleCustomizer.class})
public class SmbDeptDataPermissionAutoConfiguration {

    @Bean
    public DeptDataPermissionRule deptDataPermissionRule(PermissionCommonApi permissionApi,
                                                         List<DeptDataPermissionRuleCustomizer> customizers) {
        // In cloud mode the Permission API is usually a Feign proxy. If the application
        // exposes a local implementation (permissionApiImpl) prefer it to avoid remote calls.
        try {
            PermissionCommonApi permissionApiImpl = SpringUtil.getBean("permissionApiImpl", PermissionCommonApi.class);
            if (permissionApiImpl != null) {
                permissionApi = permissionApiImpl;
            }
        } catch (Exception ignored) {}

        // Create the rule instance.
        DeptDataPermissionRule rule = new DeptDataPermissionRule(permissionApi);
        // Allow customisers to extend the rule behaviour.
        customizers.forEach(customizer -> customizer.customize(rule));
        return rule;
    }

}




