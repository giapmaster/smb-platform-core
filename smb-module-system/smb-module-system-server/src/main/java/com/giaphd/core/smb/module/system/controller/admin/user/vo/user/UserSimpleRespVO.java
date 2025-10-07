package com.giaphd.core.smb.module.system.controller.admin.user.vo.user;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Management backend - User streamlined information Response VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserSimpleRespVO {

    @Schema(description = "User number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "User nickname", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro tray")
    private String nickname;

    @Schema(description = "departmentID", example = "I'm a user")
    private Long deptId;
    @Schema(description = "departmentname", example = "IT department")
    private String deptName;

}
