package com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.table;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Management backend - Table definition of database Response VO")
@Data
public class DatabaseTableRespVO {

    @Schema(description = "Table name", requiredMode = Schema.RequiredMode.REQUIRED, example = "yuanma")
    private String name;

    @Schema(description = "Table description", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro path source code")
    private String comment;

}
