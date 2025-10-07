package com.giaphd.core.smb.module.system.api.notify.dto;

import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "RPC Serve - Send messages to Admin or Member user Request DTO")
@Data
public class NotifySendSingleToUserReqDTO {

    @Schema(description = "userserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "userserial numberCan't be empty")
    private Long userId;

    @Schema(description = "Site letter template number", requiredMode = Schema.RequiredMode.REQUIRED, example = "USER_SEND")
    @NotEmpty(message = "Site letter template numberCan't be empty")
    private String templateCode;
    @Schema(description = "Mail template parameters")
    private Map<String, Object> templateParams;
}
