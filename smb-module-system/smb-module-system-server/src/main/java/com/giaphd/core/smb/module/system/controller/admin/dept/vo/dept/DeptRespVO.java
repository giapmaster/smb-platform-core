package com.giaphd.core.smb.module.system.controller.admin.dept.vo.dept;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Management backend - Department Information Response VO")
@Data
public class DeptRespVO {

    @Schema(description = "Department number", example = "1024")
    private Long id;

    @Schema(description = "Department name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro tray")
    private String name;

    @Schema(description = "Parent department ID", example = "1024")
    private Long parentId;

    @Schema(description = "Display order", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Integer sort;

    @Schema(description = "User number of person in charge", example = "2048")
    private Long leaderUserId;

    @Schema(description = "Contact number", example = "15601691000")
    private String phone;

    @Schema(description = "Mail", example = "yudao@iocoder.cn")
    private String email;

    @Schema(description = "state,See CommonStatusEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer status;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED, example = "Timestamp format")
    private LocalDateTime createTime;

}
