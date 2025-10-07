package com.giaphd.core.smb.module.system.controller.admin.auth.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Schema(description = "Management backend - Verification code Request VO")
@Data
public class CaptchaVerificationReqVO {

    // ========== pictureVerification codeRelated ==========
    @Schema(description = "Verification code,Verification codeOpenhour,Need to be delivered", requiredMode = Schema.RequiredMode.REQUIRED,
            example = "PfcH6mgr8tpXuMWFjvW6YVaqrswIuwmWI5dsVZSg7sGpWtDCUbHuDEXl3cFB1+VvCC/rAkSwK8Fad52FSuncVg==")
    @NotEmpty(message = "Verification codeCan't be empty", groups = CodeEnableGroup.class)
    private String captchaVerification;

    /**
     * OpenVerification codeof Group
     */
    public interface CodeEnableGroup {
    }
}
