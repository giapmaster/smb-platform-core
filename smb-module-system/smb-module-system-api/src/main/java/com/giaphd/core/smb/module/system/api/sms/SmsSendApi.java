package com.giaphd.core.smb.module.system.api.sms;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.module.system.api.sms.dto.send.SmsSendSingleToUserReqDTO;
import com.giaphd.core.smb.module.system.enums.ApiConstants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@FeignClient(name = ApiConstants.NAME) // TODO taro:fallbackFactory =
@Tag(name = "RPC Serve - Send SMS")
public interface SmsSendApi {

    String PREFIX = ApiConstants.PREFIX + "/sms/send";

    @PostMapping(PREFIX + "/send-single-admin")
    @Operation(summary = "Send a single text message to Admin user", description = "exist mobile When empty, use userId Load the corresponding Admin Mobile phone number")
    CommonResult<Long> sendSingleSmsToAdmin(@Valid @RequestBody SmsSendSingleToUserReqDTO reqDTO);

    @PostMapping(PREFIX + "/send-single-member")
    @Operation(summary = "Send a single text message to Member user", description = "exist mobile When empty, use userId Load the corresponding Member Mobile phone number")
    CommonResult<Long> sendSingleSmsToMember(@Valid @RequestBody SmsSendSingleToUserReqDTO reqDTO);

}
