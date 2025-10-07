package com.giaphd.core.smb.module.system.controller.admin.tenant.vo.packages;

import java.util.Set;

import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.common.validation.InEnum;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - Tenant package creation/Revise Request VO")
@Data
public class TenantPackageSaveReqVO {

    @Schema(description = "Package number", example = "1024")
    private Long id;

    @Schema(description = "Package name", requiredMode = Schema.RequiredMode.REQUIRED, example = "VIP")
    @NotEmpty(message = "Package nameCan't be empty")
    private String name;

    @Schema(description = "Status, see CommonStatusEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "The status cannot be empty")
    @InEnum(value = CommonStatusEnum.class, message = "The status must be {value}")
    private Integer status;

    @Schema(description = "Remark", example = "good")
    private String remark;

    @Schema(description = "Associated menu number", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Associated menu numberCan't be empty")
    private Set<Long> menuIds;

}
