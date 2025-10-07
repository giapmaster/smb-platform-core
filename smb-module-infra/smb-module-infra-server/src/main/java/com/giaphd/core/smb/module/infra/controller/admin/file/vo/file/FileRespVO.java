package com.giaphd.core.smb.module.infra.controller.admin.file.vo.file;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Management backend - document Response VO,Don't return content Field, too large")
@Data
public class FileRespVO {

    @Schema(description = "documentserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "Configuration number", requiredMode = Schema.RequiredMode.REQUIRED, example = "11")
    private Long configId;

    @Schema(description = "documentpath", requiredMode = Schema.RequiredMode.REQUIRED, example = "smb.jpg")
    private String path;

    @Schema(description = "Originaldocumentname", requiredMode = Schema.RequiredMode.REQUIRED, example = "smb.jpg")
    private String name;

    @Schema(description = "document URL", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.giaphd.com/smb.jpg")
    private String url;

    @Schema(description = "documentMIMEtype", example = "application/octet-stream")
    private String type;

    @Schema(description = "documentsize", example = "2048", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer size;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

}
