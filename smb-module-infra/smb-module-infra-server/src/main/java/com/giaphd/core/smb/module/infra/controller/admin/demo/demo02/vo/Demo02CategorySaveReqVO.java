package com.giaphd.core.smb.module.infra.controller.admin.demo.demo02.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - New example classification/Revise Request VO")
@Data
public class Demo02CategorySaveReqVO {

    @Schema(description = "serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "10304")
    private Long id;

    @Schema(description = "name", requiredMode = Schema.RequiredMode.REQUIRED, example = "taro")
    @NotEmpty(message = "nameCan't be empty")
    private String name;

    @Schema(description = "Parentserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "6080")
    @NotNull(message = "Parentserial numberCan't be empty")
    private Long parentId;

}