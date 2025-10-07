package com.giaphd.core.smb.module.system.api.sms;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.module.system.api.sms.dto.code.SmsCodeSendReqDTO;
import com.giaphd.core.smb.module.system.api.sms.dto.code.SmsCodeUseReqDTO;
import com.giaphd.core.smb.module.system.api.sms.dto.code.SmsCodeValidateReqDTO;
import com.giaphd.core.smb.module.system.enums.ApiConstants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@FeignClient(name = ApiConstants.NAME) // TODO taro:fallbackFactory =
@Tag(name = "RPC Serve - SMS verification code")
public interface SmsCodeApi {

    String PREFIX = ApiConstants.PREFIX + "/oauth2/sms/code";

    @PostMapping(PREFIX + "/send")
    @Operation(summary = "createSMS verification codeand send")
    CommonResult<Boolean> sendSmsCode(@Valid @RequestBody SmsCodeSendReqDTO reqDTO);

    @PutMapping(PREFIX + "/use")
    @Operation(summary = "verifySMS verification codeand use it")
    CommonResult<Boolean> useSmsCode(@Valid @RequestBody SmsCodeUseReqDTO reqDTO);

    @GetMapping(PREFIX + "/validate")
    @Operation(summary = "Check if the verification code is valid")
    CommonResult<Boolean> validateSmsCode(@Valid @RequestBody SmsCodeValidateReqDTO reqDTO);

}
