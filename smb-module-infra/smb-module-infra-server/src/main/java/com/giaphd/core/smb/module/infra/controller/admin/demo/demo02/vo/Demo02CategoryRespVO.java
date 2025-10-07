package com.giaphd.core.smb.module.infra.controller.admin.demo.demo02.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Management backend - Example classification Response VO")
@Data
@ExcelIgnoreUnannotated
public class Demo02CategoryRespVO {

    @Schema(description = "serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "10304")
    @ExcelProperty("serial number")
    private Long id;

    @Schema(description = "name", requiredMode = Schema.RequiredMode.REQUIRED, example = "taro")
    @ExcelProperty("name")
    private String name;

    @Schema(description = "Parentserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "6080")
    @ExcelProperty("Parentserial number")
    private Long parentId;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Creation time")
    private LocalDateTime createTime;

}