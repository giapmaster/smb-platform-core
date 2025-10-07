package com.giaphd.core.smb.module.system.controller.admin.dict.vo.type;

import static com.giaphd.core.smb.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import com.giaphd.core.smb.framework.common.pojo.PageParam;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "Management backend - Dictionary Type Pagination List Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class DictTypePageReqVO extends PageParam {

    @Schema(description = "Dictionary type name, fuzzy matching", example = "Taro tray")
    private String name;

    @Schema(description = "Dictionary type, fuzzy matching", example = "sys_common_sex")
    @Size(max = 100, message = "The dictionary type type length cannot exceed100Characters")
    private String type;

    @Schema(description = "Display status, see CommonStatusEnum Enumeration class", example = "1")
    private Integer status;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @Schema(description = "Creation time")
    private LocalDateTime[] createTime;

}
