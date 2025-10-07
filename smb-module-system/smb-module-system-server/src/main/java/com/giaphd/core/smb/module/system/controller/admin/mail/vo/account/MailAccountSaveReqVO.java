package com.giaphd.core.smb.module.system.controller.admin.mail.vo.account;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - Email account creation/Revise Request VO")
@Data
public class MailAccountSaveReqVO {

    @Schema(description = "serial number", example = "1024")
    private Long id;

    @Schema(description = "Mail", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudaoyuanma@123.com")
    @NotNull(message = "MailCan't be empty")
    @Email(message = "Must be Email Format")
    private String mail;

    @Schema(description = "username", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudao")
    @NotNull(message = "usernameCan't be empty")
    private String username;

    @Schema(description = "password", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    @NotNull(message = "passwordRequired")
    private String password;

    @Schema(description = "SMTP Server domain name", requiredMode = Schema.RequiredMode.REQUIRED, example = "www.iocoder.cn")
    @NotNull(message = "SMTP Server domain nameCan't be empty")
    private String host;

    @Schema(description = "SMTP Server Port", requiredMode = Schema.RequiredMode.REQUIRED, example = "80")
    @NotNull(message = "SMTP Server PortCan't be empty")
    private Integer port;

    @Schema(description = "Whether to enable ssl", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "Whether to enable ssl Required")
    private Boolean sslEnable;

    @Schema(description = "Whether to enable starttls", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "Whether to enable starttls Required")
    private Boolean starttlsEnable;

}
