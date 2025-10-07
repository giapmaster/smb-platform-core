package com.giaphd.core.smb.module.system.api.logger;

import static com.giaphd.core.smb.framework.common.pojo.CommonResult.success;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.module.system.api.logger.dto.LoginLogCreateReqDTO;
import com.giaphd.core.smb.module.system.service.logger.LoginLogService;

import jakarta.annotation.Resource;

@RestController // supply RESTful API Interface, give Feign Call
@Validated
public class LoginLogApiImpl implements LoginLogApi {

    @Resource
    private LoginLogService loginLogService;

    @Override
    public CommonResult<Boolean> createLoginLog(LoginLogCreateReqDTO reqDTO) {
        loginLogService.createLoginLog(reqDTO);
        return success(true);
    }

}
