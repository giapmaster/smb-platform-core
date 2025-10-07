package com.giaphd.core.smb.module.infra.controller.admin.config.vo;

import com.giaphd.core.smb.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.giaphd.core.smb.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "Management backend - Parameter configuration pagination Request VO")
@Data
public class ConfigPageReqVO extends PageParam {

    @Schema(description = "Data source name, fuzzy matching", example = "name")
    private String name;

    @Schema(description = "Parameter key name, fuzzy matching", example = "yunai.db.username")
    private String key;

    @Schema(description = "Parameter type, see SysConfigTypeEnum enumerate", example = "1")
    private Integer type;

    @Schema(description = "Creation time", example = "[2022-07-01 00:00:00,2022-07-01 23:59:59]")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
