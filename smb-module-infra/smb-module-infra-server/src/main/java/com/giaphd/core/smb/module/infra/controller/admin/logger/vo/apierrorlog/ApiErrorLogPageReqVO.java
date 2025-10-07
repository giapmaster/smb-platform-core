package com.giaphd.core.smb.module.infra.controller.admin.logger.vo.apierrorlog;

import com.giaphd.core.smb.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.giaphd.core.smb.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "Management backend - API Error log pagination Request VO")
@Data
public class ApiErrorLogPageReqVO extends PageParam {

    @Schema(description = "User number", example = "666")
    private Long userId;

    @Schema(description = "User Type", example = "1")
    private Integer userType;

    @Schema(description = "Application name", example = "dashboard")
    private String applicationName;

    @Schema(description = "Request address", example = "/xx/yy")
    private String requestUrl;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @Schema(description = "Time of exception occurrence")
    private LocalDateTime[] exceptionTime;

    @Schema(description = "Processing status", example = "0")
    private Integer processStatus;

}
