package com.giaphd.core.smb.module.system.controller.admin.dept.vo.post;

import java.time.LocalDateTime;

import com.giaphd.core.smb.framework.excel.core.annotations.DictFormat;
import com.giaphd.core.smb.framework.excel.core.convert.DictConvert;
import com.giaphd.core.smb.module.system.enums.DictTypeConstants;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Management backend - Job information Response VO")
@Data
@ExcelIgnoreUnannotated
public class PostRespVO {

    @Schema(description = "Job serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("Job serial number")
    private Long id;

    @Schema(description = "Job Name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Little potatoes")
    @ExcelProperty("Job Name")
    private String name;

    @Schema(description = "Job code", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudao")
    @ExcelProperty("Job code")
    private String code;

    @Schema(description = "Display order", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("Job sorting")
    private Integer sort;

    @Schema(description = "Status, see CommonStatusEnum Enumeration class", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "state", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.COMMON_STATUS)
    private Integer status;

    @Schema(description = "Remark", example = "HappyRemark")
    private String remark;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

}
