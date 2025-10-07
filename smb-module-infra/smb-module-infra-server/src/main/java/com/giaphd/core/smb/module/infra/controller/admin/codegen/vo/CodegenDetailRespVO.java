package com.giaphd.core.smb.module.infra.controller.admin.codegen.vo;

import com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.column.CodegenColumnRespVO;
import com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.table.CodegenTableRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "Management backend - Code generation tables and fields details Response VO")
@Data
public class CodegenDetailRespVO {

    @Schema(description = "Table definition")
    private CodegenTableRespVO table;

    @Schema(description = "Field definition")
    private List<CodegenColumnRespVO> columns;

}
