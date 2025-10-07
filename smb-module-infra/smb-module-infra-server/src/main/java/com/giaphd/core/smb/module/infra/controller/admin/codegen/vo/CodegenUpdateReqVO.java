package com.giaphd.core.smb.module.infra.controller.admin.codegen.vo;

import com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.column.CodegenColumnSaveReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.table.CodegenTableSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "Management backend - Modification of code generation tables and fields Request VO")
@Data
public class CodegenUpdateReqVO {

    @Valid // Verify embedded fields
    @NotNull(message = "The table definition cannot be empty")
    private CodegenTableSaveReqVO table;

    @Valid // Verify embedded fields
    @NotNull(message = "The field definition cannot be empty")
    private List<CodegenColumnSaveReqVO> columns;

}
