package com.giaphd.core.smb.module.system.framework.datapermission.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.giaphd.core.smb.framework.datapermission.core.rule.dept.DeptDataPermissionRuleCustomizer;
import com.giaphd.core.smb.module.system.dal.dataobject.dept.DeptDO;
import com.giaphd.core.smb.module.system.dal.dataobject.user.AdminUserDO;

/**
 * system Data permissions for modules Configuration
 *
 * @author Taro path source code
 */
@Configuration(proxyBeanMethods = false)
public class DataPermissionConfiguration {

    @Bean
    public DeptDataPermissionRuleCustomizer sysDeptDataPermissionRuleCustomizer() {
        return rule -> {
            // dept
            rule.addDeptColumn(AdminUserDO.class);
            rule.addDeptColumn(DeptDO.class, "id");
            // user
            rule.addUserColumn(AdminUserDO.class, "id");
        };
    }

}
