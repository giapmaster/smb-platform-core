package com.giaphd.core.smb.framework.datapermission.config;

import com.giaphd.core.smb.framework.datapermission.core.aop.DataPermissionAnnotationAdvisor;
import com.giaphd.core.smb.framework.datapermission.core.db.DataPermissionRuleHandler;
import com.giaphd.core.smb.framework.datapermission.core.rule.DataPermissionRule;
import com.giaphd.core.smb.framework.datapermission.core.rule.DataPermissionRuleFactory;
import com.giaphd.core.smb.framework.datapermission.core.rule.DataPermissionRuleFactoryImpl;
import com.giaphd.core.smb.framework.mybatis.core.util.MyBatisUtils;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.DataPermissionInterceptor;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

import java.util.List;

/**
 * Registers the data-permission factory, handler, and annotation advisor.
 */
@AutoConfiguration
public class SmbDataPermissionAutoConfiguration {

    @Bean
    public DataPermissionRuleFactory dataPermissionRuleFactory(List<DataPermissionRule> rules) {
        return new DataPermissionRuleFactoryImpl(rules);
    }

    @Bean
    public DataPermissionRuleHandler dataPermissionRuleHandler(MybatisPlusInterceptor interceptor,
                                                               DataPermissionRuleFactory ruleFactory) {
        // Build the rule handler and plug it into MyBatis-Plus so every query is decorated.
        DataPermissionRuleHandler handler = new DataPermissionRuleHandler(ruleFactory);
        DataPermissionInterceptor inner = new DataPermissionInterceptor(handler);
        MyBatisUtils.addInterceptor(interceptor, inner, 0);
        return handler;
    }

    @Bean
    public DataPermissionAnnotationAdvisor dataPermissionAnnotationAdvisor() {
        return new DataPermissionAnnotationAdvisor();
    }

}




