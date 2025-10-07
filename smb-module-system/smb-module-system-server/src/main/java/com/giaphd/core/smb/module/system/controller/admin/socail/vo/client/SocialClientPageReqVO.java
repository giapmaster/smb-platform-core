package com.giaphd.core.smb.module.system.controller.admin.socail.vo.client;

import com.giaphd.core.smb.framework.common.pojo.PageParam;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "Management backend - Social Client Pagination Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SocialClientPageReqVO extends PageParam {

    @Schema(description = "Application name", example = "yudaoMall")
    private String name;

    @Schema(description = "Types of social platforms", example = "31")
    private Integer socialType;

    @Schema(description = "User Type", example = "2")
    private Integer userType;

    @Schema(description = "Client number", example = "145442115")
    private String clientId;

    @Schema(description = "state", example = "1")
    private Integer status;

}
