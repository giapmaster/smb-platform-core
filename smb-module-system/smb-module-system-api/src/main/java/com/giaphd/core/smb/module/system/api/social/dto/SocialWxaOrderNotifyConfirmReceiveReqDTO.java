package com.giaphd.core.smb.module.system.api.social.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * Mini Program Order Upload Shopping Details
 *
 * @see <a href="https://developers.weixin.qq.com/miniprogram/dev/OpenApiDoc/shopping-order/normal-shopping-detail/uploadShoppingInfo.html">Upload shopping details</a>
 * @author Taro path source code
 */
@Data
public class SocialWxaOrderNotifyConfirmReceiveReqDTO {

    /**
     * WeChat order number corresponding to the original payment transaction
     */
    @NotEmpty(message = "WeChat order number corresponding to the original payment transactionCan't be empty")
    private String transactionId;

    /**
     * Express signing time
     */
    @NotNull(message = "Express signing timeCan't be empty")
    private LocalDateTime receivedTime;

}
