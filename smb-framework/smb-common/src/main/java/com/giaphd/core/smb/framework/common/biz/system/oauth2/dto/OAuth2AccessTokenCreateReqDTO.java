package com.giaphd.core.smb.framework.common.biz.system.oauth2.dto;

import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.common.validation.InEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Schema(description = "RPC – OAuth2 access token create request DTO")
@Data
public class OAuth2AccessTokenCreateReqDTO implements Serializable {

    @Schema(description = "User id", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    @NotNull(message = "User id cannot be null")
    private Long userId;

    @Schema(description = "User type, see UserTypeEnum", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "User type cannot be null")
    @InEnum(value = UserTypeEnum.class, message = "User type must be one of {value}")
    private Integer userType;

    @Schema(description = "OAuth2 client id", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudaoyuanma")
    @NotNull(message = "Client id cannot be null")
    private String clientId;

    @Schema(description = "Requested scopes", example = "user_info")
    private List<String> scopes;

}

