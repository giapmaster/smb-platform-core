package com.giaphd.core.smb.module.infra.controller.admin.codegen.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "Management backend - Create table and field definitions of code generator based on the database table structure Request VO")
@Data
public class CodegenCreateListReqVO {

    @Schema(description = "Data source configuration number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "Data source configuration numberCan't be empty")
    private Long dataSourceConfigId;

    @Schema(description = "Table name array", requiredMode = Schema.RequiredMode.REQUIRED, example = "[1, 2, 3]")
    @NotNull(message = "Table name arrayCan't be empty")
    private List<String> tableNames;

}
