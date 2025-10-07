package com.giaphd.core.smb.module.system.controller.admin.notify.vo.template;

import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.common.validation.InEnum;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - Site message template creation/Revise Request VO")
@Data
public class NotifyTemplateSaveReqVO {

    @Schema(description = "ID", example = "1024")
    private Long id;

    @Schema(description = "Template name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Test template")
    @NotEmpty(message = "Template nameCan't be empty")
    private String name;

    @Schema(description = "Template encoding", requiredMode = Schema.RequiredMode.REQUIRED, example = "SEND_TEST")
    @NotNull(message = "Template encodingCan't be empty")
    private String code;

    @Schema(description = "Template type, corresponding system_notify_template_type dictionary", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "The template type cannot be empty")
    private Integer type;

    @Schema(description = "Sender name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Potato")
    @NotEmpty(message = "Sender nameCan't be empty")
    private String nickname;

    @Schema(description = "Template content", requiredMode = Schema.RequiredMode.REQUIRED, example = "I amTemplate content")
    @NotEmpty(message = "Template contentCan't be empty")
    private String content;

    @Schema(description = "Status, see CommonStatusEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "The status cannot be empty")
    @InEnum(value = CommonStatusEnum.class, message = "The status must be {value}")
    private Integer status;

    @Schema(description = "Remark", example = "I amRemark")
    private String remark;

}
