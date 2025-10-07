package com.giaphd.core.smb.framework.dict.config;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

import com.giaphd.core.smb.framework.common.biz.system.dict.DictDataCommonApi;
import com.giaphd.core.smb.framework.dict.core.DictFrameworkUtils;

@AutoConfiguration
public class SmbDictAutoConfiguration {

    @Bean
    @SuppressWarnings("InstantiationOfUtilityClass")
    public DictFrameworkUtils dictUtils(DictDataCommonApi dictDataApi) {
        DictFrameworkUtils.init(dictDataApi);
        return new DictFrameworkUtils();
    }

}






