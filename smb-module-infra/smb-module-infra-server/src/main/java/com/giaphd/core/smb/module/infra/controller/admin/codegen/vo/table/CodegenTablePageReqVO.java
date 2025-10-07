package com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.table;

import com.giaphd.core.smb.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.giaphd.core.smb.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "Management backend - Table definition pagination Request VO")
@Data
public class CodegenTablePageReqVO extends PageParam {

    @Schema(description = "Table name, fuzzy match", example = "yudao")
    private String tableName;

    @Schema(description = "Table description, fuzzy matching", example = "Taro tray")
    private String tableComment;

    @Schema(description = "Entity, fuzzy matching", example = "Yudao")
    private String className;

    @Schema(description = "Creation time", example = "[2022-07-01 00:00:00,2022-07-01 23:59:59]")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
