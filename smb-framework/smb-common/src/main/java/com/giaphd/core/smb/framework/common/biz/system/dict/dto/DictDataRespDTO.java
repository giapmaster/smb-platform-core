package com.giaphd.core.smb.framework.common.biz.system.dict.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "RPC – Dictionary data response DTO")
@Data
public class DictDataRespDTO {

    @Schema(description = "Display label", requiredMode = Schema.RequiredMode.REQUIRED, example = "Male")
    private String label;

    @Schema(description = "Stored value", requiredMode = Schema.RequiredMode.REQUIRED, example = "iocoder")
    private String value;

    @Schema(description = "Dictionary type", requiredMode = Schema.RequiredMode.REQUIRED, example = "sys_common_sex")
    private String dictType;

    @Schema(description = "Status", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer status;

}

