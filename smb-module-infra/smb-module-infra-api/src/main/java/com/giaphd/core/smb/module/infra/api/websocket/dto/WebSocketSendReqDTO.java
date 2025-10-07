package com.giaphd.core.smb.module.infra.api.websocket.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;

@Schema(description = "RPC Service - WebSocket Message Send Request DTO")
@Data
public class WebSocketSendReqDTO {

    @Schema(description = "Session id", example = "abc")
    private String sessionId;
    @Schema(description = "User id", example = "1024")
    private Long userId;
    @Schema(description = "User type", example = "1")
    private Integer userType;

    @Schema(description = "Message type", example = "demo-message")
    @NotEmpty(message = "Message type must not be empty")
    private String messageType;
    @Schema(description = "Message content", example = "{\"name\":\"GiapHD\"}}")
    @NotEmpty(message = "Message content must not be empty")
    private String messageContent;

}
