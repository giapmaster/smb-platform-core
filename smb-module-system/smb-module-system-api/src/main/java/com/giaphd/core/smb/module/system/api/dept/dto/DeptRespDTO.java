package com.giaphd.core.smb.module.system.api.dept.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "RPC Serve - department Response DTO")
@Data
public class DeptRespDTO {

    @Schema(description = "departmentserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "departmentname", requiredMode = Schema.RequiredMode.REQUIRED, example = "R&D Department")
    private String name;

    @Schema(description = "fatherdepartmentserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long parentId;

    @Schema(description = "User number of person in charge", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long leaderUserId;

    @Schema(description = "departmentstate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer status; // See CommonStatusEnum enumerate

}
