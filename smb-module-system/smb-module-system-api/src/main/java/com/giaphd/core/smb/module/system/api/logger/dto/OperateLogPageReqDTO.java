package com.giaphd.core.smb.module.system.api.logger.dto;

import com.giaphd.core.smb.framework.common.pojo.PageParam;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(name = "RPC Serve - Operation log pagination Request DTO")
@Data
public class OperateLogPageReqDTO extends PageParam {

    @Schema(description = "Module Type", requiredMode = Schema.RequiredMode.REQUIRED, example = "Order")
    private String type;

    @Schema(description = "Module data number", requiredMode = Schema.RequiredMode.REQUIRED, example = "188")
    private Long bizId;

    @Schema(description = "User number", requiredMode = Schema.RequiredMode.REQUIRED, example = "666")
    private Long userId;

}
