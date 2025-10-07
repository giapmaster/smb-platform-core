package com.giaphd.core.smb.module.system.api.social.dto;

import java.util.HashMap;
import java.util.Map;

import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.common.validation.InEnum;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "RPC Serve - WeChat applet subscription message sending Request DTO")
@Data
public class SocialWxaSubscribeMessageSendReqDTO {

    @Schema(description = "User number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "User numberCan't be empty")
    private Long userId;
    @Schema(description = "User Type", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @InEnum(UserTypeEnum.class)
    @NotNull(message = "User TypeCan't be empty")
    private Integer userType;

    @Schema(description = "Message template title", requiredMode = Schema.RequiredMode.REQUIRED, example = "Template title")
    @NotEmpty(message = "Message template titleCan't be empty")
    private String templateTitle;

    @Schema(description = "The jump page after clicking on the template card is only available in this applet", example = "pages/indexcodefoo=bar")
    private String page; // Support with parameters, (example indexcodefoo=bar )。If this field is not filled, the template will not be jumped。

    @Schema(description = "Parameters of template content")
    private Map<String, String> messages;

    public SocialWxaSubscribeMessageSendReqDTO addMessage(String key, String value) {
        if (messages == null) {
            messages = new HashMap<>();
        }
        messages.put(key, value);
        return this;
    }

}
