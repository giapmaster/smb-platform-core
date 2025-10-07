package com.giaphd.core.smb.module.system.controller.admin.mail.vo.template;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Management backend - Email templates are simplified Response VO")
@Data
public class MailTemplateSimpleRespVO {

    @Schema(description = "Template number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "Template name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Da da da da da")
    private String name;

}
