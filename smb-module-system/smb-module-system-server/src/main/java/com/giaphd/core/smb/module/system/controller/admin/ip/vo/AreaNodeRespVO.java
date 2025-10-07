package com.giaphd.core.smb.module.system.controller.admin.ip.vo;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Management backend - Regional Node Response VO")
@Data
public class AreaNodeRespVO {

    @Schema(description = "serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "110000")
    private Integer id;

    @Schema(description = "name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Beijing")
    private String name;

    /**
     * Children nodes
     */
    private List<AreaNodeRespVO> children;

}
