package com.giaphd.core.smb.module.system.controller.admin.mail.vo.template;

import java.time.LocalDateTime;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Management backend - Last email Response VO")
@Data
public class MailTemplateRespVO {

    @Schema(description = "serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "Template name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Test name")
    private String name;

    @Schema(description = "stencilserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "test")
    private String code;

    @Schema(description = "The email account sentserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long accountId;

    @Schema(description = "Sender name", example = "Taro")
    private String nickname;

    @Schema(description = "title", requiredMode = Schema.RequiredMode.REQUIRED, example = "Registered successfully")
    private String title;

    @Schema(description = "content", requiredMode = Schema.RequiredMode.REQUIRED, example = "Hello,Registered successfullyIt's")
    private String content;

    @Schema(description = "Parameter array", example = "name,code")
    private List<String> params;

    @Schema(description = "Status, see CommonStatusEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer status;

    @Schema(description = "Remark", example = "Ultraman")
    private String remark;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

}
