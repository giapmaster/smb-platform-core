package com.giaphd.core.smb.module.system.controller.admin.sms.vo.template;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - SMS template creation/Revise Request VO")
@Data
public class SmsTemplateSaveReqVO {

    @Schema(description = "serial number", example = "1024")
    private Long id;

    @Schema(description = "SMS type, see SmsTemplateTypeEnum Enumeration class", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "SMS type cannot be empty")
    private Integer type;

    @Schema(description = "On state, see CommonStatusEnum Enumeration class", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "The on state cannot be empty")
    private Integer status;

    @Schema(description = "Template encoding", requiredMode = Schema.RequiredMode.REQUIRED, example = "test_01")
    @NotNull(message = "Template encodingCan't be empty")
    private String code;

    @Schema(description = "Template name", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudao")
    @NotNull(message = "Template nameCan't be empty")
    private String name;

    @Schema(description = "Template content", requiredMode = Schema.RequiredMode.REQUIRED, example = "Hello,{name}。You're too long{like}Now!")
    @NotNull(message = "Template contentCan't be empty")
    private String content;

    @Schema(description = "Remark", example = "Hahaha")
    private String remark;

    @Schema(description = "Short message API oftemplateserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "4383920")
    @NotNull(message = "Short message API oftemplateserial numberCan't be empty")
    private String apiTemplateId;

    @Schema(description = "Short messagecanalroadserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    @NotNull(message = "Short messagecanalroadserial numberCan't be empty")
    private Long channelId;

}
