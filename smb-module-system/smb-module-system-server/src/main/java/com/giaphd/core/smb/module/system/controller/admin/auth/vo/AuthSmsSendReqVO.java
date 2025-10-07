package com.giaphd.core.smb.module.system.controller.admin.auth.vo;

import com.giaphd.core.smb.framework.common.validation.InEnum;
import com.giaphd.core.smb.framework.common.validation.Mobile;
import com.giaphd.core.smb.module.system.enums.sms.SmsSceneEnum;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Management backend - Send mobile phone verification code Request VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthSmsSendReqVO extends CaptchaVerificationReqVO {

    @Schema(description = "Phone number", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudaoyuanma")
    @NotEmpty(message = "Phone numberCan't be empty")
    @Mobile
    private String mobile;

    @Schema(description = "SMS Scene", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "The sending scenario cannot be empty")
    @InEnum(SmsSceneEnum.class)
    private Integer scene;

}
