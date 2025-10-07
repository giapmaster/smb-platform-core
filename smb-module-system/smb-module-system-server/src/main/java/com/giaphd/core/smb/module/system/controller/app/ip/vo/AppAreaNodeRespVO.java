package com.giaphd.core.smb.module.system.controller.app.ip.vo;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "user App - Regional Node Response VO")
@Data
public class AppAreaNodeRespVO {

    @Schema(description = "serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "110000")
    private Integer id;

    @Schema(description = "name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Beijing")
    private String name;

    /**
     * Children nodes
     */
    private List<AppAreaNodeRespVO> children;

}
