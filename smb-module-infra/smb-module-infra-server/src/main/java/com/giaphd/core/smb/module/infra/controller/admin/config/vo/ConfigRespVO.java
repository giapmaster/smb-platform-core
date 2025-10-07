package com.giaphd.core.smb.module.infra.controller.admin.config.vo;

import com.giaphd.core.smb.framework.excel.core.annotations.DictFormat;
import com.giaphd.core.smb.framework.excel.core.convert.DictConvert;
import com.giaphd.core.smb.module.infra.enums.DictTypeConstants;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Management backend - Parameter configuration information Response VO")
@Data
@ExcelIgnoreUnannotated
public class ConfigRespVO {

    @Schema(description = "Parameter configuration serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("Parameter configuration serial number")
    private Long id;

    @Schema(description = "Parameter classification", requiredMode = Schema.RequiredMode.REQUIRED, example = "biz")
    @ExcelProperty("Parameter classification")
    private String category;

    @Schema(description = "Parameter name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Database name")
    @ExcelProperty("Parameter name")
    private String name;

    @Schema(description = "Parameter key name", requiredMode = Schema.RequiredMode.REQUIRED, example = "yunai.db.username")
    @ExcelProperty("Parameter key name")
    private String key;

    @Schema(description = "Parameter key value", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("Parameter key value")
    private String value;

    @Schema(description = "Parameter type, see SysConfigTypeEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "Parameter Type", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.CONFIG_TYPE)
    private Integer type;

    @Schema(description = "Is it visible", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @ExcelProperty(value = "Is it visible", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.BOOLEAN_STRING)
    private Boolean visible;

    @Schema(description = "Remark", example = "RemarkVery handsome one at a moment!")
    @ExcelProperty("Remark")
    private String remark;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED, example = "Timestamp format")
    @ExcelProperty("Creation time")
    private LocalDateTime createTime;

}
