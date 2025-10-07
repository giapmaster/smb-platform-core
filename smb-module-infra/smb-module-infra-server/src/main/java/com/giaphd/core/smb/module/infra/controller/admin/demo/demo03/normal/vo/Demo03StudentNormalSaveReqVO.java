package com.giaphd.core.smb.module.infra.controller.admin.demo.demo03.normal.vo;

import com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo03.Demo03CourseDO;
import com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo03.Demo03GradeDO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "Management backend - New students/Revise Request VO")
@Data
public class Demo03StudentNormalSaveReqVO {

    @Schema(description = "serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "8525")
    private Long id;

    @Schema(description = "name", requiredMode = Schema.RequiredMode.REQUIRED, example = "taro")
    @NotEmpty(message = "nameCan't be empty")
    private String name;

    @Schema(description = "gender", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "genderCan't be empty")
    private Integer sex;

    @Schema(description = "Date of birth", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Date of birthCan't be empty")
    private LocalDateTime birthday;

    @Schema(description = "Introduction", requiredMode = Schema.RequiredMode.REQUIRED, example = "casual")
    @NotEmpty(message = "IntroductionCan't be empty")
    private String description;

    @Schema(description = "Student Course List")
    private List<Demo03CourseDO> demo03Courses;

    @Schema(description = "Student class")
    private Demo03GradeDO demo03Grade;

}