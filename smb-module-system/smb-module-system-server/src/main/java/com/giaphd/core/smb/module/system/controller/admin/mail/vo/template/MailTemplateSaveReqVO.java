package com.giaphd.core.smb.module.system.controller.admin.mail.vo.template;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - Mail template creation/Revise Request VO")
@Data
public class MailTemplateSaveReqVO {

    @Schema(description = "serial number", example = "1024")
    private Long id;

    @Schema(description = "Template name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Test name")
    @NotNull(message = "The name cannot be empty")
    private String name;

    @Schema(description = "stencilserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "test")
    @NotNull(message = "stencilserial numberCan't be empty")
    private String code;

    @Schema(description = "The email account sentserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "The email account sentserial numberCan't be empty")
    private Long accountId;

    @Schema(description = "Sender name", example = "Taro")
    private String nickname;

    @Schema(description = "title", requiredMode = Schema.RequiredMode.REQUIRED, example = "Registered successfully")
    @NotEmpty(message = "titleCan't be empty")
    private String title;

    @Schema(description = "content", requiredMode = Schema.RequiredMode.REQUIRED, example = "Hello,Registered successfullyIt's")
    @NotEmpty(message = "contentCan't be empty")
    private String content;

    @Schema(description = "Status, see CommonStatusEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "The status cannot be empty")
    private Integer status;

    @Schema(description = "Remark", example = "Ultraman")
    private String remark;

}
