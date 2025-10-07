package com.giaphd.core.smb.module.infra.controller.admin.file.vo.config;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import java.util.Map;

@Schema(description = "Management backend - File configuration creation/Revise Request VO")
@Data
public class FileConfigSaveReqVO {

    @Schema(description = "serial number", example = "1")
    private Long id;

    @Schema(description = "Configuration name", requiredMode = Schema.RequiredMode.REQUIRED, example = "S3 - Alibaba Cloud")
    @NotNull(message = "Configuration nameCan't be empty")
    private String name;

    @Schema(description = "Memory, see FileStorageEnum Enumeration class", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "Memory cannot be empty")
    private Integer storage;

    @Schema(description = "Storage configuration,The configuration is a dynamic parameter, so use Map take over", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Storage configurationCan't be empty")
    private Map<String, Object> config;

    @Schema(description = "Remark", example = "I amRemark")
    private String remark;

}
