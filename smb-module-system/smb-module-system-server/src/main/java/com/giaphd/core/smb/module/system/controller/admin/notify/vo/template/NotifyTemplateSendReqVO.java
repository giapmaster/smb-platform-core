package com.giaphd.core.smb.module.system.controller.admin.notify.vo.template;

import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - Send in-site letter templates Request VO")
@Data
public class NotifyTemplateSendReqVO {

    @Schema(description = "userid", requiredMode = Schema.RequiredMode.REQUIRED, example = "01")
    @NotNull(message = "useridCan't be empty")
    private Long userId;

    @Schema(description = "usertype", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "usertypeCan't be empty")
    private Integer userType;

    @Schema(description = "Template encoding", requiredMode = Schema.RequiredMode.REQUIRED, example = "01")
    @NotEmpty(message = "Template encodingCan't be empty")
    private String templateCode;

    @Schema(description = "Template parameters")
    private Map<String, Object> templateParams;

}
