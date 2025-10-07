package com.giaphd.core.smb.module.system.controller.admin.logger.vo.operatelog;

import static com.giaphd.core.smb.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import com.giaphd.core.smb.framework.common.pojo.PageParam;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Management backend - Operation log paging list Request VO")
@Data
public class OperateLogPageReqVO extends PageParam {

    @Schema(description = "User number", example = "Taro tray")
    private Long userId;

    @Schema(description = "Operation module business number", example = "1")
    private Long bizId;

    @Schema(description = "Operation module, simulation matching", example = "Order")
    private String type;

    @Schema(description = "Operation name, simulation matching", example = "createOrder")
    private String subType;

    @Schema(description = "Operation details, simulation matching", example = "Modify the number to 1 User information")
    private String action;

    @Schema(description = "Start time", example = "[2022-07-01 00:00:00,2022-07-01 23:59:59]")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
