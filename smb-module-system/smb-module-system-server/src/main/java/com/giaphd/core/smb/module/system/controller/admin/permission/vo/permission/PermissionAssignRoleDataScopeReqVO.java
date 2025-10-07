package com.giaphd.core.smb.module.system.controller.admin.permission.vo.permission;

import java.util.Collections;
import java.util.Set;

import com.giaphd.core.smb.framework.common.validation.InEnum;
import com.giaphd.core.smb.module.system.enums.permission.DataScopeEnum;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - Grant data permissions to roles Request VO")
@Data
public class PermissionAssignRoleDataScopeReqVO {

    @Schema(description = "Role number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "Role numberCan't be empty")
    private Long roleId;

    @Schema(description = "Data range, see DataScopeEnum Enumeration class", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "Data range cannot be empty")
    @InEnum(value = DataScopeEnum.class, message = "The data range must be {value}")
    private Integer dataScope;

    @Schema(description = "Department number list, only range type is DEPT_CUSTOM This field only needs to", example = "1,3,5")
    private Set<Long> dataScopeDeptIds = Collections.emptySet(); // reveal all the details

}
