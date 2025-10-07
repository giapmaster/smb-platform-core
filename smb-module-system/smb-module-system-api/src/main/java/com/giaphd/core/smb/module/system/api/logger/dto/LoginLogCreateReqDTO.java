package com.giaphd.core.smb.module.system.api.logger.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "RPC Serve - Login log creation Request DTO")
@Data
public class LoginLogCreateReqDTO {

    @Schema(description = "Log types, see LoginLogTypeEnum Enumeration class", requiredMode = Schema.RequiredMode.REQUIRED, example = "1" )
    @NotNull(message = "Log type cannot be empty")
    private Integer logType;

    @Schema(description = "Link Tracking Number", requiredMode = Schema.RequiredMode.REQUIRED, example = "89aca178-a370-411c-ae02-3f0d672be4ab")
    private String traceId;

    @Schema(description = "User number", example = "666")
    private Long userId;
    @Schema(description = "User type, see UserTypeEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "2" )
    @NotNull(message = "User type cannot be empty")
    private Integer userType;
    @Schema(description = "User account", example = "yudao")
    @Size(max = 30, message = "User accountThe length cannot exceed30Characters")
    private String username; // No more compulsory verification username Not empty, because Member When logging in, there is no username(mobile)!

    @Schema(description = "Login results, see LoginResultEnum Enumeration class", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "The login result cannot be empty")
    private Integer result;

    @Schema(description = "user IP", requiredMode = Schema.RequiredMode.REQUIRED, example = "127.0.0.1")
    @NotEmpty(message = "user IP Can't be empty")
    private String userIp;

    @Schema(description = "Browser UserAgent", requiredMode = Schema.RequiredMode.REQUIRED, example = "Mozilla/5.0")
    private String userAgent;

}
