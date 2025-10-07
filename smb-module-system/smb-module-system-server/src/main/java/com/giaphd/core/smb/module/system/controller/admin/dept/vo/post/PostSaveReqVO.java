package com.giaphd.core.smb.module.system.controller.admin.dept.vo.post;

import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.common.validation.InEnum;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Management backend - Job creation/Revise Request VO")
@Data
public class PostSaveReqVO {

    @Schema(description = "Job number", example = "1024")
    private Long id;

    @Schema(description = "Job Name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Little potatoes")
    @NotBlank(message = "Job NameCan't be empty")
    @Size(max = 50, message = "Job NameThe length cannot exceed 50 Characters")
    private String name;

    @Schema(description = "Job code", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudao")
    @NotBlank(message = "Job codeCan't be empty")
    @Size(max = 64, message = "Job codeThe length cannot exceed64Characters")
    private String code;

    @Schema(description = "Display order", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "Display orderCan't be empty")
    private Integer sort;

    @Schema(description = "state", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @InEnum(CommonStatusEnum.class)
    private Integer status;

    @Schema(description = "Remark", example = "HappyRemark")
    private String remark;

}