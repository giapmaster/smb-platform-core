package com.giaphd.core.smb.module.system.controller.admin.permission.vo.role;

import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.common.validation.InEnum;
import com.mzt.logapi.starter.annotation.DiffLogField;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Management backend - Role creation/renew Request VO")
@Data
public class RoleSaveReqVO {

    @Schema(description = "Role number", example = "1")
    private Long id;

    @Schema(description = "Role name", requiredMode = Schema.RequiredMode.REQUIRED, example = "administrator")
    @NotBlank(message = "Role nameCan't be empty")
    @Size(max = 30, message = "Role nameThe length cannot exceed 30 Characters")
    @DiffLogField(name = "Role name")
    private String name;

    @NotBlank(message = "The character logo cannot be empty")
    @Size(max = 100, message = "The length of the character logo cannot exceed 100 Characters")
    @Schema(description = "Character logo", requiredMode = Schema.RequiredMode.REQUIRED, example = "ADMIN")
    @DiffLogField(name = "Character logo")
    private String code;

    @Schema(description = "Display order", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "Display orderCan't be empty")
    @DiffLogField(name = "Display order")
    private Integer sort;

    @Schema(description = "state", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    @DiffLogField(name = "state")
    @NotNull(message = "stateCan't be empty")
    @InEnum(value = CommonStatusEnum.class, message = "stateMust be {value}")
    private Integer status;

    @Schema(description = "Remark", example = "I'm a character")
    @Size(max = 500, message = "RemarkThe length cannot exceed 500 Characters")
    @DiffLogField(name = "Remark")
    private String remark;

}
