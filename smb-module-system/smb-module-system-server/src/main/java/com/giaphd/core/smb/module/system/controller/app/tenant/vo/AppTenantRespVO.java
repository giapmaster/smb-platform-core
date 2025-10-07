package com.giaphd.core.smb.module.system.controller.app.tenant.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "user App - Tenant Response VO")
@Data
public class AppTenantRespVO {

    @Schema(description = "Tenantserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "Tenantname", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro tray")
    private String name;

}
