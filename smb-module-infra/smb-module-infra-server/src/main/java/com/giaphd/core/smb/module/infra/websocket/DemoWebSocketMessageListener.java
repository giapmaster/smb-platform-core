package com.giaphd.core.smb.module.infra.websocket;

import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.websocket.core.listener.WebSocketMessageListener;
import com.giaphd.core.smb.framework.websocket.core.sender.WebSocketMessageSender;
import com.giaphd.core.smb.framework.websocket.core.util.WebSocketFrameworkUtils;
import com.giaphd.core.smb.module.infra.websocket.message.DemoReceiveMessage;
import com.giaphd.core.smb.module.infra.websocket.message.DemoSendMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketSession;

/**
 * WebSocket Example: Single message
 *
 * @author Taro path source code
 */
@Component
public class DemoWebSocketMessageListener implements WebSocketMessageListener<DemoSendMessage> {

    @SuppressWarnings("SpringJavaAutowiredFieldsWarningInspection")
    @Autowired(required = false) // because smb.websocket.enable Configuration item can be closed WebSocket function, so here we can only do not force injection
    private WebSocketMessageSender webSocketMessageSender;

    @Override
    public void onMessage(WebSocketSession session, DemoSendMessage message) {
        Long fromUserId = WebSocketFrameworkUtils.getLoginUserId(session);
        // Situation 1: Single sending
        if (message.getToUserId() != null) {
            DemoReceiveMessage toMessage = new DemoReceiveMessage().setFromUserId(fromUserId)
                    .setText(message.getText()).setSingle(true);
            webSocketMessageSender.sendObject(UserTypeEnum.ADMIN.getValue(), message.getToUserId(), // To the designated user
                    "demo-message-receive", toMessage);
            return;
        }
        // Situation 2: Group sending
        DemoReceiveMessage toMessage = new DemoReceiveMessage().setFromUserId(fromUserId)
                .setText(message.getText()).setSingle(false);
        webSocketMessageSender.sendObject(UserTypeEnum.ADMIN.getValue(), // To all users
                "demo-message-receive", toMessage);
    }

    @Override
    public String getType() {
        return "demo-message-send";
    }

}
