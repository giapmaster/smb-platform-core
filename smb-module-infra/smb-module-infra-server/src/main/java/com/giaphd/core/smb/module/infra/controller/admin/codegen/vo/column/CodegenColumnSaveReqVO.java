package com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.column;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotNull;

@Schema(description = "Management backend - Code generation field definition creation/Revise Request VO")
@Data
public class CodegenColumnSaveReqVO {

    @Schema(description = "serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "surfaceserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "surfaceserial numberCan't be empty")
    private Long tableId;

    @Schema(description = "Field name", requiredMode = Schema.RequiredMode.REQUIRED, example = "user_age")
    @NotNull(message = "Field nameCan't be empty")
    private String columnName;

    @Schema(description = "Field Type", requiredMode = Schema.RequiredMode.REQUIRED, example = "int(11)")
    @NotNull(message = "Field TypeCan't be empty")
    private String dataType;

    @Schema(description = "Field Description", requiredMode = Schema.RequiredMode.REQUIRED, example = "age")
    @NotNull(message = "Field DescriptionCan't be empty")
    private String columnComment;

    @Schema(description = "Whether to allow empty", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "Whether to allow emptyCan't be empty")
    private Boolean nullable;

    @Schema(description = "Whether the primary key", requiredMode = Schema.RequiredMode.REQUIRED, example = "false")
    @NotNull(message = "Whether the primary keyCan't be empty")
    private Boolean primaryKey;

    @Schema(description = "Sort", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    @NotNull(message = "SortCan't be empty")
    private Integer ordinalPosition;

    @Schema(description = "Java Attribute Type", requiredMode = Schema.RequiredMode.REQUIRED, example = "userAge")
    @NotNull(message = "Java Attribute TypeCan't be empty")
    private String javaType;

    @Schema(description = "Java Attribute name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Integer")
    @NotNull(message = "Java Attribute nameCan't be empty")
    private String javaField;

    @Schema(description = "Dictionary Type", example = "sys_gender")
    private String dictType;

    @Schema(description = "Data Example", example = "1024")
    private String example;

    @Schema(description = "Whether Create Create field for operation", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "Whether Create Create field for operationCan't be empty")
    private Boolean createOperation;

    @Schema(description = "Whether Update Update field", requiredMode = Schema.RequiredMode.REQUIRED, example = "false")
    @NotNull(message = "Whether Update Update fieldCan't be empty")
    private Boolean updateOperation;

    @Schema(description = "Whether List Query operation fields", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "Whether List Query operation fieldsCan't be empty")
    private Boolean listOperation;

    @Schema(description = "List Query the condition type of the operation, see CodegenColumnListConditionEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "LIKE")
    @NotNull(message = "List The query operation's condition type cannot be empty")
    private String listOperationCondition;

    @Schema(description = "Whether List Return fields for query operations", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "Whether List Return fields for query operationsCan't be empty")
    private Boolean listOperationResult;

    @Schema(description = "Display Type", requiredMode = Schema.RequiredMode.REQUIRED, example = "input")
    @NotNull(message = "Display TypeCan't be empty")
    private String htmlType;

}
