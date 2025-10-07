package com.giaphd.core.smb.module.system.controller.admin.oauth2.vo.client;

import java.util.List;

import org.hibernate.validator.constraints.URL;

import com.giaphd.core.smb.framework.common.util.json.JsonUtils;

import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - OAuth2 Client creation/Revise Request VO")
@Data
public class OAuth2ClientSaveReqVO {

    @Schema(description = "serial number", example = "1024")
    private Long id;

    @Schema(description = "Clientserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "tudou")
    @NotNull(message = "Clientserial numberCan't be empty")
    private String clientId;

    @Schema(description = "Client Key", requiredMode = Schema.RequiredMode.REQUIRED, example = "fan")
    @NotNull(message = "Client KeyCan't be empty")
    private String secret;

    @Schema(description = "Application name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Potato")
    @NotNull(message = "Application nameCan't be empty")
    private String name;

    @Schema(description = "Application icon", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn/xx.png")
    @NotNull(message = "Application iconCan't be empty")
    @URL(message = "Application iconofaddressIncorrect")
    private String logo;

    @Schema(description = "Application Description", example = "I'm an app")
    private String description;

    @Schema(description = "Status, see CommonStatusEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "The status cannot be empty")
    private Integer status;

    @Schema(description = "The validity period of the access token", requiredMode = Schema.RequiredMode.REQUIRED, example = "8640")
    @NotNull(message = "The validity period of the access tokenCan't be empty")
    private Integer accessTokenValiditySeconds;

    @Schema(description = "The validity period of the refresh token", requiredMode = Schema.RequiredMode.REQUIRED, example = "8640000")
    @NotNull(message = "The validity period of the refresh tokenCan't be empty")
    private Integer refreshTokenValiditySeconds;

    @Schema(description = "Redirectable URI address", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn")
    @NotNull(message = "Redirectable URI addressCan't be empty")
    private List<@NotEmpty(message = "Redirected URI Can't be empty") @URL(message = "Redirected URI Incorrect format") String> redirectUris;

    @Schema(description = "Authorization type, see OAuth2GrantTypeEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "password")
    @NotNull(message = "Authorization TypeCan't be empty")
    private List<String> authorizedGrantTypes;

    @Schema(description = "Scope of authorization", example = "user_info")
    private List<String> scopes;

    @Schema(description = "automaticpassofScope of authorization", example = "user_info")
    private List<String> autoApproveScopes;

    @Schema(description = "Permissions", example = "system:user:query")
    private List<String> authorities;

    @Schema(description = "resource", example = "1024")
    private List<String> resourceIds;

    @Schema(description = "Additional Information", example = "{yunai: true}")
    private String additionalInformation;

    @AssertTrue(message = "Additional InformationMust be JSON Format")
    public boolean isAdditionalInformationJson() {
        return StrUtil.isEmpty(additionalInformation) || JsonUtils.isJson(additionalInformation);
    }

}
