package com.giaphd.core.smb.module.infra.api.file.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;

@Schema(description = "RPC Service - File Create Request DTO")
@Data
public class FileCreateReqDTO {

    @Schema(description = "Original file name", example = "xxx.png")
    private String name;

    @Schema(description = "File directory", example = "xxx")
    private String directory;

    @Schema(description = "MIME type of the file", example = "image/png")
    private String type;

    @Schema(description = "File content", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "File content must not be empty")
    private byte[] content;

}
