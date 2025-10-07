package com.giaphd.core.smb.module.system.controller.admin.notice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Management backend - Notice Announcement Creation/Revise Request VO")
@Data
public class NoticeSaveReqVO {

    @Schema(description = "Job Announcement Number", example = "1024")
    private Long id;

    @Schema(description = "Announcement title", requiredMode = Schema.RequiredMode.REQUIRED, example = "Small blogger")
    @NotBlank(message = "Announcement titleCan't be empty")
    @Size(max = 50, message = "Announcement titleCan't exceed50Characters")
    private String title;

    @Schema(description = "Announcement Type", requiredMode = Schema.RequiredMode.REQUIRED, example = "Small blogger")
    @NotNull(message = "Announcement TypeCan't be empty")
    private Integer type;

    @Schema(description = "Announcement content", requiredMode = Schema.RequiredMode.REQUIRED, example = "Half-life coding")
    private String content;

    @Schema(description = "Status, see CommonStatusEnum Enumeration class", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer status;

}
