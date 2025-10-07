package com.giaphd.core.smb.module.system.api.user.dto;

import java.util.Set;

import com.fhs.core.trans.vo.VO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "RPC Serve - Admin user Response DTO")
@Data
public class AdminUserRespDTO implements VO {

    @Schema(description = "user ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "userNick name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Little King")
    private String nickname;

    @Schema(description = "Account status", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer status; // See CommonStatusEnum enumerate

    @Schema(description = "Department number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long deptId;

    @Schema(description = "Job number array", requiredMode = Schema.RequiredMode.REQUIRED, example = "[1, 3]")
    private Set<Long> postIds;

    @Schema(description = "phone number", requiredMode = Schema.RequiredMode.REQUIRED, example = "15601691300")
    private String mobile;

    @Schema(description = "useravatar", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn/1.png")
    private String avatar;

}
