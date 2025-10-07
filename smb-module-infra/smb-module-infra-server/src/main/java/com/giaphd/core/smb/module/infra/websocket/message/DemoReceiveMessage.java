package com.giaphd.core.smb.module.infra.websocket.message;

import lombok.Data;

/**
 * Example:server -> client Synchronize messages
 *
 * @author Taro path source code
 */
@Data
public class DemoReceiveMessage {

    /**
     * Recipient number
     */
    private Long fromUserId;
    /**
     * content
     */
    private String text;

    /**
     * Whether to chat alone
     */
    private Boolean single;

}
