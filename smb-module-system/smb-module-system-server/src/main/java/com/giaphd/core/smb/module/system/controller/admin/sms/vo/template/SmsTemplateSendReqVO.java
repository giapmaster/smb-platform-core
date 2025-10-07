package com.giaphd.core.smb.module.system.controller.admin.sms.vo.template;

import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - Send text message template Request VO")
@Data
public class SmsTemplateSendReqVO {

    @Schema(description = "Phone number", requiredMode = Schema.RequiredMode.REQUIRED, example = "15601691300")
    @NotNull(message = "Phone numberCan't be empty")
    private String mobile;

    @Schema(description = "Template encoding", requiredMode = Schema.RequiredMode.REQUIRED, example = "test_01")
    @NotNull(message = "Template encodingCan't be empty")
    private String templateCode;

    @Schema(description = "Template parameters")
    private Map<String, Object> templateParams;

}
