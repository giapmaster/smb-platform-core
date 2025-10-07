package com.giaphd.core.smb.module.system.controller.admin.user.vo.profile;

import org.hibernate.validator.constraints.Length;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Schema(description = "Management backend - User personal center update password Request VO")
@Data
public class UserProfileUpdatePasswordReqVO {

    @Schema(description = "Old Password", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    @NotEmpty(message = "Old PasswordCan't be empty")
    @Length(min = 4, max = 16, message = "Password length is 4-16 Bit")
    private String oldPassword;

    @Schema(description = "New Password", requiredMode = Schema.RequiredMode.REQUIRED, example = "654321")
    @NotEmpty(message = "New PasswordCan't be empty")
    @Length(min = 4, max = 16, message = "Password length is 4-16 Bit")
    private String newPassword;

}
