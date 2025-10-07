package com.giaphd.core.smb.module.infra.controller.admin.file.vo.file;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - File creation Request VO")
@Data
public class FileCreateReqVO {

    @NotNull(message = "File configuration number cannot be empty")
    @Schema(description = "File configuration number", requiredMode = Schema.RequiredMode.REQUIRED, example = "11")
    private Long configId;

    @NotNull(message = "The file path cannot be empty")
    @Schema(description = "File path", requiredMode = Schema.RequiredMode.REQUIRED, example = "smb.jpg")
    private String path;

    @NotNull(message = "The original file name cannot be empty")
    @Schema(description = "Original file name", requiredMode = Schema.RequiredMode.REQUIRED, example = "smb.jpg")
    private String name;

    @NotNull(message = "document URLCan't be empty")
    @Schema(description = "document URL", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.giaphd.com/smb.jpg")
    private String url;

    @Schema(description = "document MIME type", example = "application/octet-stream")
    private String type;

    @Schema(description = "documentsize", example = "2048", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer size;

}
