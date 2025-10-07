package com.giaphd.core.smb.module.system.controller.admin.tenant.vo.packages;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - Tenant packages are simple Response VO")
@Data
public class TenantPackageSimpleRespVO {

    @Schema(description = "Package number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "Package numberCan't be empty")
    private Long id;

    @Schema(description = "Package name", requiredMode = Schema.RequiredMode.REQUIRED, example = "VIP")
    @NotNull(message = "Package nameCan't be empty")
    private String name;

}
