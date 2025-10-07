package com.giaphd.core.smb.module.system.api.sms.dto.code;

import com.giaphd.core.smb.framework.common.validation.InEnum;
import com.giaphd.core.smb.framework.common.validation.Mobile;
import com.giaphd.core.smb.module.system.enums.sms.SmsSceneEnum;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "RPC Serve - Use of SMS verification code Request DTO")
@Data
public class SmsCodeUseReqDTO {

    @Schema(description = "Phone number", requiredMode = Schema.RequiredMode.REQUIRED, example = "15601691300")
    @Mobile
    @NotEmpty(message = "Phone numberCan't be empty")
    private String mobile;

    @Schema(description = "Send scene", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "Send sceneCan't be empty")
    @InEnum(SmsSceneEnum.class)
    private Integer scene;

    @Schema(description = "Verification code", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotEmpty(message = "Verification code")
    private String code;

    @Schema(description = "send IP", requiredMode = Schema.RequiredMode.REQUIRED, example = "10.20.30.40")
    @NotEmpty(message = "use IP Can't be empty")
    private String usedIp;

}
