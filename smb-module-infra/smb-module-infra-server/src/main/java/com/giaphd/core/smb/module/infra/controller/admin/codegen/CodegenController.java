package com.giaphd.core.smb.module.infra.controller.admin.codegen;

import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.ZipUtil;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.CodegenCreateListReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.CodegenDetailRespVO;
import com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.CodegenPreviewRespVO;
import com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.CodegenUpdateReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.table.CodegenTablePageReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.table.CodegenTableRespVO;
import com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.table.DatabaseTableRespVO;
import com.giaphd.core.smb.module.infra.convert.codegen.CodegenConvert;
import com.giaphd.core.smb.module.infra.dal.dataobject.codegen.CodegenColumnDO;
import com.giaphd.core.smb.module.infra.dal.dataobject.codegen.CodegenTableDO;
import com.giaphd.core.smb.module.infra.service.codegen.CodegenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import static com.giaphd.core.smb.framework.common.pojo.CommonResult.success;
import static com.giaphd.core.smb.framework.security.core.util.SecurityFrameworkUtils.getLoginUserNickname;
import static com.giaphd.core.smb.module.infra.framework.file.core.utils.FileTypeUtils.writeAttachment;

@Tag(name = "Management backend - Code Generator")
@RestController
@RequestMapping("/infra/codegen")
@Validated
public class CodegenController {

    @Resource
    private CodegenService codegenService;

    @GetMapping("/db/table/list")
    @Operation(summary = "Obtain the table definition list that comes with the database", description = "Will filter out the imported ones Codegen Table of")
    @Parameters({
            @Parameter(name = "dataSourceConfigId", description = "Data source configuration number", required = true, example = "1"),
            @Parameter(name = "name", description = "Table name, fuzzy matching", example = "yudao"),
            @Parameter(name = "comment", description = "Description, fuzzy matching", example = "Taro tray")
    })
    @PreAuthorize("@ss.hasPermission('infra:codegen:query')")
    public CommonResult<List<DatabaseTableRespVO>> getDatabaseTableList(
            @RequestParam(value = "dataSourceConfigId") Long dataSourceConfigId,
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "comment", required = false) String comment) {
        return success(codegenService.getDatabaseTableList(dataSourceConfigId, name, comment));
    }

    @GetMapping("/table/list")
    @Operation(summary = "Get a list of table definitions")
    @Parameter(name = "dataSourceConfigId", description = "Data source configuration number", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('infra:codegen:query')")
    public CommonResult<List<CodegenTableRespVO>> getCodegenTableList(@RequestParam(value = "dataSourceConfigId") Long dataSourceConfigId) {
        List<CodegenTableDO> list = codegenService.getCodegenTableList(dataSourceConfigId);
        return success(BeanUtils.toBean(list, CodegenTableRespVO.class));
    }

    @GetMapping("/table/page")
    @Operation(summary = "Obtain table definition pagination")
    @PreAuthorize("@ss.hasPermission('infra:codegen:query')")
    public CommonResult<PageResult<CodegenTableRespVO>> getCodegenTablePage(@Valid CodegenTablePageReqVO pageReqVO) {
        PageResult<CodegenTableDO> pageResult = codegenService.getCodegenTablePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CodegenTableRespVO.class));
    }

    @GetMapping("/detail")
    @Operation(summary = "Get details of tables and fields")
    @Parameter(name = "tableId", description = "Table number", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('infra:codegen:query')")
    public CommonResult<CodegenDetailRespVO> getCodegenDetail(@RequestParam("tableId") Long tableId) {
        CodegenTableDO table = codegenService.getCodegenTable(tableId);
        List<CodegenColumnDO> columns = codegenService.getCodegenColumnListByTableId(tableId);
        // Assemble back
        return success(CodegenConvert.INSTANCE.convert(table, columns));
    }

    @Operation(summary = "Based on databaseTable ofStructure, createCode GeneratorTable ofand field definitions")
    @PostMapping("/create-list")
    @PreAuthorize("@ss.hasPermission('infra:codegen:create')")
    public CommonResult<List<Long>> createCodegenList(@Valid @RequestBody CodegenCreateListReqVO reqVO) {
        return success(codegenService.createCodegenList(getLoginUserNickname(), reqVO));
    }

    @Operation(summary = "Update the databaseTable ofand field definitions")
    @PutMapping("/update")
    @PreAuthorize("@ss.hasPermission('infra:codegen:update')")
    public CommonResult<Boolean> updateCodegen(@Valid @RequestBody CodegenUpdateReqVO updateReqVO) {
        codegenService.updateCodegen(updateReqVO);
        return success(true);
    }

    @Operation(summary = "Based on databaseTable ofStructure, synchronize databaseTable ofand field definitions")
    @PutMapping("/sync-from-db")
    @Parameter(name = "tableId", description = "Table number", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('infra:codegen:update')")
    public CommonResult<Boolean> syncCodegenFromDB(@RequestParam("tableId") Long tableId) {
        codegenService.syncCodegenFromDB(tableId);
        return success(true);
    }

    @Operation(summary = "Delete the databaseTable ofand field definitions")
    @DeleteMapping("/delete")
    @Parameter(name = "tableId", description = "Table number", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('infra:codegen:delete')")
    public CommonResult<Boolean> deleteCodegen(@RequestParam("tableId") Long tableId) {
        codegenService.deleteCodegen(tableId);
        return success(true);
    }

    @Operation(summary = "æ‰¹é‡Delete the databaseTable ofand field definitions")
    @DeleteMapping("/delete-list")
    @Parameter(name = "tableIds", description = "Table numberList", required = true)
    @PreAuthorize("@ss.hasPermission('infra:codegen:delete')")
    public CommonResult<Boolean> deleteCodegenList(@RequestParam("tableIds") List<Long> tableIds) {
        codegenService.deleteCodegenList(tableIds);
        return success(true);
    }

    @Operation(summary = "Preview the generated code")
    @GetMapping("/preview")
    @Parameter(name = "tableId", description = "Table number", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('infra:codegen:preview')")
    public CommonResult<List<CodegenPreviewRespVO>> previewCodegen(@RequestParam("tableId") Long tableId) {
        Map<String, String> codes = codegenService.generationCodes(tableId);
        return success(CodegenConvert.INSTANCE.convert(codes));
    }

    @Operation(summary = "Download the generated code")
    @GetMapping("/download")
    @Parameter(name = "tableId", description = "Table number", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('infra:codegen:download')")
    public void downloadCodegen(@RequestParam("tableId") Long tableId,
                                HttpServletResponse response) throws IOException {
        // Generate code
        Map<String, String> codes = codegenService.generationCodes(tableId);
        // Build zip Bag
        String[] paths = codes.keySet().toArray(new String[0]);
        ByteArrayInputStream[] ins = codes.values().stream().map(IoUtil::toUtf8Stream).toArray(ByteArrayInputStream[]::new);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        ZipUtil.zip(outputStream, paths, ins);
        // Output
        writeAttachment(response, "codegen.zip", outputStream.toByteArray());
    }

}

