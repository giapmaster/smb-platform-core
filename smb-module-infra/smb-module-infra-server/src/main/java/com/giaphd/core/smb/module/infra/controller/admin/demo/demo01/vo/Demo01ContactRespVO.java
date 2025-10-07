package com.giaphd.core.smb.module.infra.controller.admin.demo.demo01.vo;

import com.giaphd.core.smb.framework.excel.core.annotations.DictFormat;
import com.giaphd.core.smb.framework.excel.core.convert.DictConvert;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Management backend - Sample Contact Response VO")
@Data
@ExcelIgnoreUnannotated
public class Demo01ContactRespVO {

    @Schema(description = "serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "21555")
    @ExcelProperty("serial number")
    private Long id;

    @Schema(description = "name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Zhang San")
    @ExcelProperty("name")
    private String name;

    @Schema(description = "gender", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "gender", converter = DictConvert.class)
    @DictFormat("system_user_sex") // TODO Code optimization: It is recommended to set the corresponding one DictTypeConstants In the enumeration class
    private Integer sex;

    @Schema(description = "Year of birth", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Year of birth")
    private LocalDateTime birthday;

    @Schema(description = "Introduction", requiredMode = Schema.RequiredMode.REQUIRED, example = "You're right")
    @ExcelProperty("Introduction")
    private String description;

    @Schema(description = "avatar")
    @ExcelProperty("avatar")
    private String avatar;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Creation time")
    private LocalDateTime createTime;

}