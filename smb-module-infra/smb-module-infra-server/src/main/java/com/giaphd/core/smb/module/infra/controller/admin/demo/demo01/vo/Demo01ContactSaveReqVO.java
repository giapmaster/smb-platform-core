package com.giaphd.core.smb.module.infra.controller.admin.demo.demo01.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Management backend - Sample contacts added/Revise Request VO")
@Data
public class Demo01ContactSaveReqVO {

    @Schema(description = "serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "21555")
    private Long id;

    @Schema(description = "name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Zhang San")
    @NotEmpty(message = "nameCan't be empty")
    private String name;

    @Schema(description = "gender", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "genderCan't be empty")
    private Integer sex;

    @Schema(description = "Year of birth", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Year of birthCan't be empty")
    private LocalDateTime birthday;

    @Schema(description = "Introduction", requiredMode = Schema.RequiredMode.REQUIRED, example = "You're right")
    @NotEmpty(message = "IntroductionCan't be empty")
    private String description;

    @Schema(description = "avatar")
    private String avatar;

}