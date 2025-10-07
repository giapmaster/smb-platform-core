package com.giaphd.core.smb.module.infra.api.logger;

import com.giaphd.core.smb.framework.common.biz.infra.logger.ApiAccessLogCommonApi;
import com.giaphd.core.smb.framework.common.biz.infra.logger.dto.ApiAccessLogCreateReqDTO;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.module.infra.service.logger.ApiAccessLogService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

import static com.giaphd.core.smb.framework.common.pojo.CommonResult.success;

@RestController // supply RESTful API Interface, give Feign Call
@Validated
public class ApiAccessLogApiImpl implements ApiAccessLogCommonApi {

    @Resource
    private ApiAccessLogService apiAccessLogService;

    @Override
    public CommonResult<Boolean> createApiAccessLog(ApiAccessLogCreateReqDTO createDTO) {
        apiAccessLogService.createApiAccessLog(createDTO);
        return success(true);
    }

}
