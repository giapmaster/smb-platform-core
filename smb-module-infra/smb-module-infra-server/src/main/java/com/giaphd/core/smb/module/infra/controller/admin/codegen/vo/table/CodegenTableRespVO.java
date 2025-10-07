package com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.table;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Management backend - Code generation table definition Response VO")
@Data
public class CodegenTableRespVO {

    @Schema(description = "serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "Generate scene, see CodegenSceneEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer scene;

    @Schema(description = "Table name", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudao")
    private String tableName;

    @Schema(description = "Table description", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro tray")
    private String tableComment;

    @Schema(description = "Remark", example = "I amRemark")
    private String remark;

    @Schema(description = "Module name", requiredMode = Schema.RequiredMode.REQUIRED, example = "system")
    private String moduleName;

    @Schema(description = "Business name", requiredMode = Schema.RequiredMode.REQUIRED, example = "codegen")
    private String businessName;

    @Schema(description = "Class Name", requiredMode = Schema.RequiredMode.REQUIRED, example = "CodegenTable")
    private String className;

    @Schema(description = "Class Description", requiredMode = Schema.RequiredMode.REQUIRED, example = "Table definition for code generator")
    private String classComment;

    @Schema(description = "author", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro traySource code")
    private String author;

    @Schema(description = "Template type, see CodegenTemplateTypeEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer templateType;

    @Schema(description = "Front-end type, see CodegenFrontTypeEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "20")
    private Integer frontType;

    @Schema(description = "Parent Menuserial number", example = "1024")
    private Long parentMenuId;

    @Schema(description = "The main tableserial number", example = "2048")
    private Long masterTableId;
    @Schema(description = "Subtable associationThe main tableFieldsserial number", example = "4096")
    private Long subJoinColumnId;
    @Schema(description = "Is the main table and the subtable one-to-many", example = "4096")
    private Boolean subJoinMany;

    @Schema(description = "Parent field of the tree tableserial number", example = "8192")
    private Long treeParentColumnId;
    @Schema(description = "Tree table name fieldserial number", example = "16384")
    private Long treeNameColumnId;

    @Schema(description = "Primary keyserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Integer dataSourceConfigId;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "Update time", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime updateTime;

}
