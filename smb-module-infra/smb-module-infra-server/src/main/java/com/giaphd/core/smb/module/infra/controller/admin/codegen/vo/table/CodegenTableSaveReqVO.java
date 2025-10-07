package com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.table;

import cn.hutool.core.util.ObjectUtil;
import com.giaphd.core.smb.module.infra.enums.codegen.CodegenSceneEnum;
import com.giaphd.core.smb.module.infra.enums.codegen.CodegenTemplateTypeEnum;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Management backend - Code generation table definition creation/Revise Response VO")
@Data
public class CodegenTableSaveReqVO {

    @Schema(description = "serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "Generate scene, see CodegenSceneEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "The import type cannot be empty")
    private Integer scene;

    @Schema(description = "Table name", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudao")
    @NotNull(message = "Table nameCan't be empty")
    private String tableName;

    @Schema(description = "Table description", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro tray")
    @NotNull(message = "Table descriptionCan't be empty")
    private String tableComment;

    @Schema(description = "Remark", example = "I amRemark")
    private String remark;

    @Schema(description = "Module name", requiredMode = Schema.RequiredMode.REQUIRED, example = "system")
    @NotNull(message = "Module nameCan't be empty")
    private String moduleName;

    @Schema(description = "Business name", requiredMode = Schema.RequiredMode.REQUIRED, example = "codegen")
    @NotNull(message = "Business nameCan't be empty")
    private String businessName;

    @Schema(description = "Class Name", requiredMode = Schema.RequiredMode.REQUIRED, example = "CodegenTable")
    @NotNull(message = "Class NameCan't be empty")
    private String className;

    @Schema(description = "Class Description", requiredMode = Schema.RequiredMode.REQUIRED, example = "Table definition for code generator")
    @NotNull(message = "Class DescriptionCan't be empty")
    private String classComment;

    @Schema(description = "author", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro traySource code")
    @NotNull(message = "authorCan't be empty")
    private String author;

    @Schema(description = "Template type, see CodegenTemplateTypeEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "The template type cannot be empty")
    private Integer templateType;

    @Schema(description = "Front-end type, see CodegenFrontTypeEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "20")
    @NotNull(message = "The front-end type cannot be empty")
    private Integer frontType;

    @Schema(description = "Parent Menuserial number", example = "1024")
    private Long parentMenuId;

    @Schema(description = "The main tableserial number", example = "2048")
    private Long masterTableId;
    @Schema(description = "Subtable associationThe main tableFieldsserial number", example = "4096")
    private Long subJoinColumnId;
    @Schema(description = "Is the main table and the subtable one-to-many", example = "4096")
    private Boolean subJoinMany;

    @Schema(description = "The parent of the tree tableFieldsserial number", example = "8192")
    private Long treeParentColumnId;
    @Schema(description = "The name of the tree tableFieldsserial number", example = "16384")
    private Long treeNameColumnId;

    @AssertTrue(message = "The menu of the upper level cannot be empty, please go [ReviseGenerate configuration -> Generate information] Interface, settings“Advanced menu”Fields")
    @JsonIgnore
    public boolean isParentMenuIdValid() {
        // The generated scene isManagement backendWhen settingAdvanced menu, otherwise the generated menu SQL It's a parent-level menu
        return ObjectUtil.notEqual(getScene(), CodegenSceneEnum.ADMIN.getScene())
                || getParentMenuId() != null;
    }

    @AssertTrue(message = "The associated parent table information is incomplete")
    @JsonIgnore
    public boolean isSubValid() {
        return ObjectUtil.notEqual(getTemplateType(), CodegenTemplateTypeEnum.SUB)
                || (ObjectUtil.isAllNotEmpty(masterTableId, subJoinColumnId, subJoinMany));
    }

    @AssertTrue(message = "The associated tree table information is incomplete")
    @JsonIgnore
    public boolean isTreeValid() {
        return ObjectUtil.notEqual(templateType, CodegenTemplateTypeEnum.TREE)
                || (ObjectUtil.isAllNotEmpty(treeParentColumnId, treeNameColumnId));
    }

}
