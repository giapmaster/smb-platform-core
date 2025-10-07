package com.giaphd.core.smb.module.infra.controller.admin.logger.vo.apiaccesslog;

import com.giaphd.core.smb.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.giaphd.core.smb.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "Management backend - API Access log pagination Request VO")
@Data
public class ApiAccessLogPageReqVO extends PageParam {

    @Schema(description = "User number", example = "666")
    private Long userId;

    @Schema(description = "User Type", example = "2")
    private Integer userType;

    @Schema(description = "Application name", example = "dashboard")
    private String applicationName;

    @Schema(description = "Request address, fuzzy match", example = "/xxx/yyy")
    private String requestUrl;

    @Schema(description = "Start time", example = "[2022-07-01 00:00:00, 2022-07-01 23:59:59]")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] beginTime;

    @Schema(description = "Execution time,Greater than or equal to, unit: milliseconds", example = "100")
    private Integer duration;

    @Schema(description = "Result code", example = "0")
    private Integer resultCode;

}
