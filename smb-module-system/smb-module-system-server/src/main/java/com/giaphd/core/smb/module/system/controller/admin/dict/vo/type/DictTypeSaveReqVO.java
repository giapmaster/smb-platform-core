package com.giaphd.core.smb.module.system.controller.admin.dict.vo.type;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Management backend - Dictionary type creation/Revise Request VO")
@Data
public class DictTypeSaveReqVO {

    @Schema(description = "Dictionary type number", example = "1024")
    private Long id;

    @Schema(description = "Dictionary name", requiredMode = Schema.RequiredMode.REQUIRED, example = "gender")
    @NotBlank(message = "Dictionary nameCan't be empty")
    @Size(max = 100, message = "The length of the dictionary type name cannot exceed100Characters")
    private String name;

    @Schema(description = "Dictionary Type", requiredMode = Schema.RequiredMode.REQUIRED, example = "sys_common_sex")
    @NotNull(message = "Dictionary TypeCan't be empty")
    @Size(max = 100, message = "Dictionary TypeThe type length cannot exceed 100 Characters")
    private String type;

    @Schema(description = "Status, see CommonStatusEnum Enumeration class", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "The status cannot be empty")
    private Integer status;

    @Schema(description = "Remark", example = "HappyRemark")
    private String remark;

}
