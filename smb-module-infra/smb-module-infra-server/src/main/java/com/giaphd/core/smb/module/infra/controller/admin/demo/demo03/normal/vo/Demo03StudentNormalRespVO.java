package com.giaphd.core.smb.module.infra.controller.admin.demo.demo03.normal.vo;

import com.giaphd.core.smb.framework.excel.core.annotations.DictFormat;
import com.giaphd.core.smb.framework.excel.core.convert.DictConvert;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Management backend - student Response VO")
@Data
@ExcelIgnoreUnannotated
public class Demo03StudentNormalRespVO {

    @Schema(description = "serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "8525")
    @ExcelProperty("serial number")
    private Long id;

    @Schema(description = "name", requiredMode = Schema.RequiredMode.REQUIRED, example = "taro")
    @ExcelProperty("name")
    private String name;

    @Schema(description = "gender", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "gender", converter = DictConvert.class)
    @DictFormat("system_user_sex") // TODO Code optimization: It is recommended to set the corresponding one DictTypeConstants In the enumeration class
    private Integer sex;

    @Schema(description = "Date of birth", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Date of birth")
    private LocalDateTime birthday;

    @Schema(description = "Introduction", requiredMode = Schema.RequiredMode.REQUIRED, example = "casual")
    @ExcelProperty("Introduction")
    private String description;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Creation time")
    private LocalDateTime createTime;

}