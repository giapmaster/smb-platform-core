package com.giaphd.core.smb.module.system.controller.admin.dept.vo.post;

import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Management backend - Refinement of job information Response VO")
@Data
public class PostSimpleRespVO {

    @Schema(description = "Job serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("Job serial number")
    private Long id;

    @Schema(description = "Job Name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Little potatoes")
    @ExcelProperty("Job Name")
    private String name;

}
