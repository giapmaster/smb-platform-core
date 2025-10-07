package com.giaphd.core.smb.module.system.api.social.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "RPC Serve - Mobile information of WeChat applets Response DTO")
@Data
public class SocialWxPhoneNumberInfoRespDTO {

    @Schema(description = "The mobile phone number bound by the user (there will be a zone code for the foreign mobile phone number)", requiredMode = Schema.RequiredMode.REQUIRED, example = "021-13579246810")
    private String phoneNumber;

    @Schema(description = "Mobile phone number without area code", requiredMode = Schema.RequiredMode.REQUIRED, example = "13579246810")
    private String purePhoneNumber;
    @Schema(description = "Area Code", requiredMode = Schema.RequiredMode.REQUIRED, example = "021")
    private String countryCode;

}
