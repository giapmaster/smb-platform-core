package com.giaphd.core.smb.module.system.controller.admin.dict.vo.data;

import java.time.LocalDateTime;

import com.giaphd.core.smb.framework.excel.core.annotations.DictFormat;
import com.giaphd.core.smb.framework.excel.core.convert.DictConvert;
import com.giaphd.core.smb.module.system.enums.DictTypeConstants;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Management backend - Dictionary data information Response VO")
@Data
@ExcelIgnoreUnannotated
public class DictDataRespVO {

    @Schema(description = "Dictionary data number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("Dictionary encoding")
    private Long id;

    @Schema(description = "Display order", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("Dictionary sorting")
    private Integer sort;

    @Schema(description = "Dictionary tags", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro tray")
    @ExcelProperty("Dictionary tags")
    private String label;

    @Schema(description = "Dictionary Value", requiredMode = Schema.RequiredMode.REQUIRED, example = "iocoder")
    @ExcelProperty("Dictionary key value")
    private String value;

    @Schema(description = "Dictionary Type", requiredMode = Schema.RequiredMode.REQUIRED, example = "sys_common_sex")
    @ExcelProperty("Dictionary Type")
    private String dictType;

    @Schema(description = "state,See CommonStatusEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "state", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.COMMON_STATUS)
    private Integer status;

    @Schema(description = "Color Type,default、primary、success、info、warning、danger", example = "default")
    private String colorType;

    @Schema(description = "css style", example = "btn-visible")
    private String cssClass;

    @Schema(description = "Remark", example = "I'm a character")
    private String remark;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED, example = "Timestamp format")
    private LocalDateTime createTime;

}
