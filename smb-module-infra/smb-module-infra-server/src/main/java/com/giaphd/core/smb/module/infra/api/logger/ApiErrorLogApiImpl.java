package com.giaphd.core.smb.module.infra.api.logger;

import com.giaphd.core.smb.framework.common.biz.infra.logger.ApiErrorLogCommonApi;
import com.giaphd.core.smb.framework.common.biz.infra.logger.dto.ApiErrorLogCreateReqDTO;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.module.infra.service.logger.ApiErrorLogService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

import static com.giaphd.core.smb.framework.common.pojo.CommonResult.success;

@RestController // supply RESTful API Interface, give Feign Call
@Validated
public class ApiErrorLogApiImpl implements ApiErrorLogCommonApi {

    @Resource
    private ApiErrorLogService apiErrorLogService;

    @Override
    public CommonResult<Boolean> createApiErrorLog(ApiErrorLogCreateReqDTO createDTO) {
        apiErrorLogService.createApiErrorLog(createDTO);
        return success(true);
    }

}
