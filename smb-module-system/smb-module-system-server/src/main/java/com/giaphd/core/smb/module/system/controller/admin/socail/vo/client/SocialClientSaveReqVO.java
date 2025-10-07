package com.giaphd.core.smb.module.system.controller.admin.socail.vo.client;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.common.validation.InEnum;
import com.giaphd.core.smb.module.system.enums.social.SocialTypeEnum;

import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - Social client creation/Revise Request VO")
@Data
public class SocialClientSaveReqVO {

    @Schema(description = "serial number", example = "27162")
    private Long id;

    @Schema(description = "Application name", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudaoMall")
    @NotNull(message = "Application nameCan't be empty")
    private String name;

    @Schema(description = "Types of social platforms", requiredMode = Schema.RequiredMode.REQUIRED, example = "31")
    @NotNull(message = "Types of social platformsCan't be empty")
    @InEnum(SocialTypeEnum.class)
    private Integer socialType;

    @Schema(description = "User Type", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "User TypeCan't be empty")
    @InEnum(UserTypeEnum.class)
    private Integer userType;

    @Schema(description = "Clientserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "wwd411c69a39ad2e54")
    @NotNull(message = "Clientserial numberCan't be empty")
    private String clientId;

    @Schema(description = "Client Key", requiredMode = Schema.RequiredMode.REQUIRED, example = "peter")
    @NotNull(message = "Client KeyCan't be empty")
    private String clientSecret;

    @Schema(description = "AuthorizationsquareofnetPageansweruseserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "2000045")
    private String agentId;

    @Schema(description = "state", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "stateCan't be empty")
    @InEnum(CommonStatusEnum.class)
    private Integer status;

    @AssertTrue(message = "agentId Can't be empty")
    @JsonIgnore
    public boolean isAgentIdValid() {
        // If it is a corporate WeChat, you must fill in it agentId property
        return !Objects.equals(socialType, SocialTypeEnum.WECHAT_ENTERPRISE.getType())
                || !StrUtil.isEmpty(agentId);
    }

}
