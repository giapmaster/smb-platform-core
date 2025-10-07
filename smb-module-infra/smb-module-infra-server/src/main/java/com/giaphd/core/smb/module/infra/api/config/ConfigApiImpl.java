package com.giaphd.core.smb.module.infra.api.config;

import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.module.infra.dal.dataobject.config.ConfigDO;
import com.giaphd.core.smb.module.infra.service.config.ConfigService;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import static com.giaphd.core.smb.framework.common.pojo.CommonResult.success;

@RestController // supply RESTful API Interface, give Feign Call
@Validated
public class ConfigApiImpl implements ConfigApi {

    @Resource
    private ConfigService configService;

    @Override
    public CommonResult<String> getConfigValueByKey(String key) {
        ConfigDO config = configService.getConfigByKey(key);
        return success(config != null ? config.getValue() : null);
    }

}
