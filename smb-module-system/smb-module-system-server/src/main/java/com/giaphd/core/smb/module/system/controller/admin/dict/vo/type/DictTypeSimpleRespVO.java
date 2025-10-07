package com.giaphd.core.smb.module.system.controller.admin.dict.vo.type;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Management backend - Dictionary type streamlined information Response VO")
@Data
public class DictTypeSimpleRespVO {

    @Schema(description = "Dictionary type number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "Dictionary type name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro tray")
    private String name;

    @Schema(description = "Dictionary Type", requiredMode = Schema.RequiredMode.REQUIRED, example = "sys_common_sex")
    private String type;

}
