package com.giaphd.core.smb.module.system.api.sms.dto.send;

import java.util.Map;

import com.giaphd.core.smb.framework.common.validation.Mobile;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Schema(description = "RPC Serve - Send text messages to Admin or Member user Request DTO")
@Data
public class SmsSendSingleToUserReqDTO {

    @Schema(description = "userserial number", example = "1024")
    private Long userId;
    @Schema(description = "Phone number", requiredMode = Schema.RequiredMode.REQUIRED, example = "15601691300")
    @Mobile
    private String mobile;

    @Schema(description = "SMS template number", requiredMode = Schema.RequiredMode.REQUIRED, example = "USER_SEND")
    @NotEmpty(message = "SMS template numberCan't be empty")
    private String templateCode;
    @Schema(description = "SMS template parameters")
    private Map<String, Object> templateParams;

}
