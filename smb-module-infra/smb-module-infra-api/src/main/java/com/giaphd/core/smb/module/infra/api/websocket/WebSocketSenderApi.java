package com.giaphd.core.smb.module.infra.api.websocket;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.framework.common.util.json.JsonUtils;
import com.giaphd.core.smb.module.infra.api.websocket.dto.WebSocketSendReqDTO;
import com.giaphd.core.smb.module.infra.enums.ApiConstants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@FeignClient(name = ApiConstants.NAME) // TODO: fallbackFactory =
@Tag(name = "RPC Service - WebSocket Sender") // Wrapper for WebSocketMessageSender, provided for other modules
public interface WebSocketSenderApi {

    String PREFIX = ApiConstants.PREFIX + "/websocket";

    @PostMapping(PREFIX + "/send")
    @Operation(summary = "Send WebSocket message")
    CommonResult<Boolean> send(@Valid @RequestBody WebSocketSendReqDTO message);

    /**
     * Send a message to a specific user
     *
     * @param userType user type
     * @param userId user id
     * @param messageType message type
     * @param messageContent message content in JSON format
     */
    default void send(Integer userType, Long userId, String messageType, String messageContent) {
        send(new WebSocketSendReqDTO().setUserType(userType).setUserId(userId)
                .setMessageType(messageType).setMessageContent(messageContent)).checkError();
    }

    /**
     * Send a message to a specific user type
     *
     * @param userType user type
     * @param messageType message type
     * @param messageContent message content in JSON format
     */
    default void send(Integer userType, String messageType, String messageContent) {
        send(new WebSocketSendReqDTO().setUserType(userType)
                .setMessageType(messageType).setMessageContent(messageContent)).checkError();
    }

    /**
     * Send a message to a specific session
     *
     * @param sessionId session id
     * @param messageType message type
     * @param messageContent message content in JSON format
     */
    default void send(String sessionId, String messageType, String messageContent) {
        send(new WebSocketSendReqDTO().setSessionId(sessionId)
                .setMessageType(messageType).setMessageContent(messageContent)).checkError();
    }

    default void sendObject(Integer userType, Long userId, String messageType, Object messageContent) {
        send(userType, userId, messageType, JsonUtils.toJsonString(messageContent));
    }

    default void sendObject(Integer userType, String messageType, Object messageContent) {
        send(userType, messageType, JsonUtils.toJsonString(messageContent));
    }

    default void sendObject(String sessionId, String messageType, Object messageContent) {
        send(sessionId, messageType, JsonUtils.toJsonString(messageContent));
    }

}
