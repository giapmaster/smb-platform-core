package com.giaphd.core.smb.module.system.controller.admin.oauth2.vo.client;

import com.giaphd.core.smb.framework.common.pojo.PageParam;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "Management backend - OAuth2 Client pagination Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OAuth2ClientPageReqVO extends PageParam {

    @Schema(description = "Application name, fuzzy matching", example = "Potato")
    private String name;

    @Schema(description = "Status, see CommonStatusEnum enumerate", example = "1")
    private Integer status;

}
