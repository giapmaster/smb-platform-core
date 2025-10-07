package com.giaphd.core.smb.module.infra.controller.admin.config.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Management backend - Parameter configuration creation/Revise Request VO")
@Data
public class ConfigSaveReqVO {

    @Schema(description = "Parameter configuration serial number", example = "1024")
    private Long id;

    @Schema(description = "Parameter grouping", requiredMode = Schema.RequiredMode.REQUIRED, example = "biz")
    @NotEmpty(message = "Parameter groupingCan't be empty")
    @Size(max = 50, message = "Parameter name cannot exceed 50 Characters")
    private String category;

    @Schema(description = "Parameter name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Database name")
    @NotBlank(message = "Parameter nameCan't be empty")
    @Size(max = 100, message = "Parameter name cannot exceed 100 Characters")
    private String name;

    @Schema(description = "Parameter key name", requiredMode = Schema.RequiredMode.REQUIRED, example = "yunai.db.username")
    @NotBlank(message = "Parameter key nameé•¿åº¦Can't be empty")
    @Size(max = 100, message = "Parameter key nameThe length cannot exceed 100 Characters")
    private String key;

    @Schema(description = "Parameter key value", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotBlank(message = "Parameter key valueCan't be empty")
    @Size(max = 500, message = "Parameter key valueThe length cannot exceed 500 Characters")
    private String value;

    @Schema(description = "Is it visible", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "Is it visibleCan't be empty")
    private Boolean visible;

    @Schema(description = "Remark", example = "RemarkVery handsome one at a moment!")
    private String remark;

}

