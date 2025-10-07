package com.giaphd.core.smb.module.system.controller.admin.user.vo.user;

import static com.giaphd.core.smb.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import com.giaphd.core.smb.framework.common.pojo.PageParam;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Schema(description = "Management backend - User pagination Request VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserPageReqVO extends PageParam {

    @Schema(description = "User account, fuzzy matching", example = "yudao")
    private String username;

    @Schema(description = "Mobile phone number, fuzzy matching", example = "yudao")
    private String mobile;

    @Schema(description = "Display status, see CommonStatusEnum Enumeration class", example = "1")
    private Integer status;

    @Schema(description = "Creation time", example = "[2022-07-01 00:00:00, 2022-07-01 23:59:59]")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "Department numbering, filter sub-departments at the same time", example = "1024")
    private Long deptId;

    @Schema(description = "Role number", example = "1024")
    private Long roleId;

}
