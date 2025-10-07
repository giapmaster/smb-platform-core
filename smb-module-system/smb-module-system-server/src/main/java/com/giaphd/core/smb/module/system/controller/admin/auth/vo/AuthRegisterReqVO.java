package com.giaphd.core.smb.module.system.controller.admin.auth.vo;


import org.hibernate.validator.constraints.Length;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Management backend - Register Request VO")
@Data
public class AuthRegisterReqVO extends CaptchaVerificationReqVO {

    @Schema(description = "User account", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudao")
    @NotBlank(message = "User accountCan't be empty")
    @Pattern(regexp = "^[a-zA-Z0-9]{4,30}$", message = "User accountDepend on number、letter composition")
    @Size(min = 4, max = 30, message = "User accountThe length is 4-30 Characters")
    private String username;

    @Schema(description = "User nickname", requiredMode = Schema.RequiredMode.REQUIRED, example = "taro")
    @NotBlank(message = "User nicknameCan't be empty")
    @Size(max = 30, message = "User nicknameThe length cannot exceed 30 Characters")
    private String nickname;

    @Schema(description = "password", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    @NotEmpty(message = "passwordCan't be empty")
    @Length(min = 4, max = 16, message = "passwordThe length is 4-16 Bit")
    private String password;
}