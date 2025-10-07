package com.giaphd.core.smb.module.system.controller.admin.permission.vo.permission;

import java.util.Collections;
import java.util.Set;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - Give users roles Request VO")
@Data
public class PermissionAssignUserRoleReqVO {

    @Schema(description = "User number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "User numberCan't be empty")
    private Long userId;

    @Schema(description = "Role number list", example = "1,3,5")
    private Set<Long> roleIds = Collections.emptySet(); // reveal all the details

}
