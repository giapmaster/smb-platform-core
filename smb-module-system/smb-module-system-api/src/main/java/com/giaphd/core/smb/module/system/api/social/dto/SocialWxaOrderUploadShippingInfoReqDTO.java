package com.giaphd.core.smb.module.system.api.social.dto;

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
public class SocialWxaOrderUploadShippingInfoReqDTO {

    /**
     * Logistics Model - Physical logistics distribution adopts the express delivery company to perform physical logistics distribution
     */
    public static final Integer LOGISTICS_TYPE_EXPRESS = 1;
    /**
     * Logistics Model - Virtual products, virtual products, such as phone bill recharge, point cards, etc., without physical delivery
     */
    public static final Integer LOGISTICS_TYPE_VIRTUAL = 3;
    /**
     * Logistics Model - User pickup
     */
    public static final Integer LOGISTICS_TYPE_PICK_UP = 4;

    /**
     * Payer, payer information(openid)
     */
    @NotEmpty(message = "Payer, payer information(openid)Can't be empty")
    private String openid;

    /**
     * WeChat order number corresponding to the original payment transaction
     */
    @NotEmpty(message = "WeChat order number corresponding to the original payment transactionCan't be empty")
    private String transactionId;

    /**
     * Logistics Model
     */
    @NotNull(message = "Logistics ModelCan't be empty")
    private Integer logisticsType;
    /**
     * Logistics Delivery Order Number
     */
    private String logisticsNo;
    /**
     * Logistics Company Number
     *
     * @see <a href="https://developers.weixin.qq.com/miniprogram/dev/platform-capabilities/industry/express/business/express_search.html#%E8%8E%B7%E5%8F%96%E8%BF%90%E5%8A%9Bid%E5%88%97%E8%A1%A8get-delivery-list">Introduction to Logistics Query Plug-in</a>
     */
    private String expressCompany;
    /**
     * Product Information
     */
    @NotEmpty(message = "Product InformationCan't be empty")
    private String itemDesc;
    /**
     * Recipient's mobile number
     */
    @NotEmpty(message = "Recipient's mobile number")
    private String receiverContact;

}
