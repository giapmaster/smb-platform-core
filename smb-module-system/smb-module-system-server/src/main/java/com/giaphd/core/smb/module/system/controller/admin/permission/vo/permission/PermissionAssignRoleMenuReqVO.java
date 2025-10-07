package com.giaphd.core.smb.module.system.controller.admin.permission.vo.permission;

import java.util.Collections;
import java.util.Set;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - Give the character menu Request VO")
@Data
public class PermissionAssignRoleMenuReqVO {

    @Schema(description = "Role number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "Role numberCan't be empty")
    private Long roleId;

    @Schema(description = "Menu number list", example = "1,3,5")
    private Set<Long> menuIds = Collections.emptySet(); // reveal all the details

}
