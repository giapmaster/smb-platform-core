package com.giaphd.core.smb.module.system.controller.admin.auth.vo;

import org.hibernate.validator.constraints.Length;

import com.giaphd.core.smb.framework.common.validation.Mobile;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Management backend - Reset account password by text message Request VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResetPasswordReqVO {

    @Schema(description = "password", requiredMode = Schema.RequiredMode.REQUIRED, example = "1234")
    @NotEmpty(message = "passwordCan't be empty")
    @Length(min = 4, max = 16, message = "passwordThe length is 4-16 Bit")
    private String password;

    @Schema(description = "Phone number", requiredMode = Schema.RequiredMode.REQUIRED, example = "13312341234")
    @NotEmpty(message = "Phone numberCan't be empty")
    @Mobile
    private String mobile;

    @Schema(description = "Mobile SMS Verification Code", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    @NotEmpty(message = "cell phoneMobile SMS Verification CodeCan't be empty")
    private String code;
}