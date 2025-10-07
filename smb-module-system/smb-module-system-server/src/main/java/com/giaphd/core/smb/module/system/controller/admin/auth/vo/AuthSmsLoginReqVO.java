package com.giaphd.core.smb.module.system.controller.admin.auth.vo;

import com.giaphd.core.smb.framework.common.validation.Mobile;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Management backend - Login of SMS verification code Request VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthSmsLoginReqVO {

    @Schema(description = "Phone number", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudaoyuanma")
    @NotEmpty(message = "Phone numberCan't be empty")
    @Mobile
    private String mobile;

    @Schema(description = "SMS verification code", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotEmpty(message = "The verification code cannot be empty")
    private String code;

}
