package com.giaphd.core.smb.module.infra.controller.admin.db.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotNull;

@Schema(description = "Management backend - Data source configuration creation/Revise Request VO")
@Data
public class DataSourceConfigSaveReqVO {

    @Schema(description = "Primary key number", example = "1024")
    private Long id;

    @Schema(description = "Data source name", requiredMode = Schema.RequiredMode.REQUIRED, example = "test")
    @NotNull(message = "Data source nameCan't be empty")
    private String name;

    @Schema(description = "Data source connection", requiredMode = Schema.RequiredMode.REQUIRED, example = "jdbc:mysql://127.0.0.1:3306/ruoyi-vue-pro")
    @NotNull(message = "Data source connectionCan't be empty")
    private String url;

    @Schema(description = "username", requiredMode = Schema.RequiredMode.REQUIRED, example = "root")
    @NotNull(message = "usernameCan't be empty")
    private String username;

    @Schema(description = "password", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    @NotNull(message = "passwordCan't be empty")
    private String password;

}
