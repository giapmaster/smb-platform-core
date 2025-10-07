package com.giaphd.core.smb.module.system.api.social.dto;

import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.common.validation.InEnum;
import com.giaphd.core.smb.module.system.enums.social.SocialTypeEnum;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "RPC Serve - Unbind social users Request DTO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SocialUserBindReqDTO {

    @Schema(description = "User number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "User numberCan't be empty")
    private Long userId;
    @Schema(description = "User Type", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @InEnum(UserTypeEnum.class)
    @NotNull(message = "User TypeCan't be empty")
    private Integer userType;

    @Schema(description = "Types of social platforms", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @InEnum(SocialTypeEnum.class)
    @NotNull(message = "Types of social platformsCan't be empty")
    private Integer socialType;
    @Schema(description = "Authorization code", requiredMode = Schema.RequiredMode.REQUIRED, example = "zsw")
    @NotEmpty(message = "Authorization codeCan't be empty")
    private String code;
    @Schema(description = "state", requiredMode = Schema.RequiredMode.REQUIRED, example = "qtw")
    @NotEmpty(message = "state Can't be empty")
    private String state;

}
