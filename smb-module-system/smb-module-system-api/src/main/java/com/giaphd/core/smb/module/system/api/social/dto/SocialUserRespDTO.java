package com.giaphd.core.smb.module.system.api.social.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "RPC Serve - Social users Response DTO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SocialUserRespDTO {

    @Schema(description = "Social users openid", requiredMode = Schema.RequiredMode.REQUIRED, example = "zsw")
    private String openid;

    @Schema(description = "Social usersNickname", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro path source code")
    private String nickname;

    @Schema(description = "Social usersAvatar", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn/1.jpg")
    private String avatar;

    @Schema(description = "Associated user number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long userId;

}
