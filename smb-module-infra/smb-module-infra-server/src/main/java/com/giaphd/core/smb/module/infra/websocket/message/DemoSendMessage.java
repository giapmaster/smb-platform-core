package com.giaphd.core.smb.module.infra.websocket.message;

import lombok.Data;

/**
 * Example:client -> server Send a message
 *
 * @author Taro path source code
 */
@Data
public class DemoSendMessage {

    /**
     * To whom
     *
     * If empty, the instructions are sent to everyone
     */
    private Long toUserId;
    /**
     * content
     */
    private String text;

}
