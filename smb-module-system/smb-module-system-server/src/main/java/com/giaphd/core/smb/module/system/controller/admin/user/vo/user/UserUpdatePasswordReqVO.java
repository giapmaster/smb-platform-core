package com.giaphd.core.smb.module.system.controller.admin.user.vo.user;

import org.hibernate.validator.constraints.Length;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - User update password Request VO")
@Data
public class UserUpdatePasswordReqVO {

    @Schema(description = "User number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "User numberCan't be empty")
    private Long id;

    @Schema(description = "password", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    @NotEmpty(message = "passwordCan't be empty")
    @Length(min = 4, max = 16, message = "passwordlengthfor 4-16 Bit")
    private String password;

}
