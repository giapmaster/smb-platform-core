package com.giaphd.core.smb.module.system.controller.admin.sms.vo.channel;

import org.hibernate.validator.constraints.URL;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - SMS channel creation/Revise Request VO")
@Data
public class SmsChannelSaveReqVO {

    @Schema(description = "serial number", example = "1024")
    private Long id;

    @Schema(description = "SMS signature", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro path source code")
    @NotNull(message = "SMS signatureCan't be empty")
    private String signature;

    @Schema(description = "Channel coding, see SmsChannelEnum Enumeration class", requiredMode = Schema.RequiredMode.REQUIRED, example = "YUN_PIAN")
    @NotNull(message = "Channel code cannot be empty")
    private String code;

    @Schema(description = "Enabled", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "EnabledCan't be empty")
    private Integer status;

    @Schema(description = "Remark", example = "tasty!")
    private String remark;

    @Schema(description = "Short message API Account", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudao")
    @NotNull(message = "Short message API AccountCan't be empty")
    private String apiKey;

    @Schema(description = "Short message API The key", example = "yuanma")
    private String apiSecret;

    @Schema(description = "Short messagesendCallback URL", example = "http://www.iocoder.cn")
    @URL(message = "Callback URL Incorrect format")
    private String callbackUrl;

}
