package com.giaphd.core.smb.module.infra.controller.admin.demo.demo02;

import com.giaphd.core.smb.framework.apilog.core.annotation.ApiAccessLog;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.framework.excel.core.util.ExcelUtils;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo02.vo.Demo02CategoryListReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo02.vo.Demo02CategoryRespVO;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo02.vo.Demo02CategorySaveReqVO;
import com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo02.Demo02CategoryDO;
import com.giaphd.core.smb.module.infra.service.demo.demo02.Demo02CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static com.giaphd.core.smb.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.giaphd.core.smb.framework.common.pojo.CommonResult.success;

@Tag(name = "Management backend - Example classification")
@RestController
@RequestMapping("/infra/demo02-category")
@Validated
public class Demo02CategoryController {

    @Resource
    private Demo02CategoryService demo02CategoryService;

    @PostMapping("/create")
    @Operation(summary = "createExample classification")
    @PreAuthorize("@ss.hasPermission('infra:demo02-category:create')")
    public CommonResult<Long> createDemo02Category(@Valid @RequestBody Demo02CategorySaveReqVO createReqVO) {
        return success(demo02CategoryService.createCategory(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "renewExample classification")
    @PreAuthorize("@ss.hasPermission('infra:demo02-category:update')")
    public CommonResult<Boolean> updateDemo02Category(@Valid @RequestBody Demo02CategorySaveReqVO updateReqVO) {
        demo02CategoryService.updateCategory(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "deleteExample classification")
    @Parameter(name = "id", description = "serial number", required = true)
    @PreAuthorize("@ss.hasPermission('infra:demo02-category:delete')")
    public CommonResult<Boolean> deleteDemo02Category(@RequestParam("id") Long id) {
        demo02CategoryService.deleteCategory(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "getExample classification")
    @Parameter(name = "id", description = "serial number", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('infra:demo02-category:query')")
    public CommonResult<Demo02CategoryRespVO> getDemo02Category(@RequestParam("id") Long id) {
        Demo02CategoryDO demo02Category = demo02CategoryService.getCategory(id);
        return success(BeanUtils.toBean(demo02Category, Demo02CategoryRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "getExample classificationList")
    @PreAuthorize("@ss.hasPermission('infra:demo02-category:query')")
    public CommonResult<List<Demo02CategoryRespVO>> getDemo02CategoryList(@Valid Demo02CategoryListReqVO listReqVO) {
        List<Demo02CategoryDO> list = demo02CategoryService.getCategoryList(listReqVO);
        return success(BeanUtils.toBean(list, Demo02CategoryRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "ExportExample classification Excel")
    @PreAuthorize("@ss.hasPermission('infra:demo02-category:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDemo02CategoryExcel(@Valid Demo02CategoryListReqVO listReqVO,
                                          HttpServletResponse response) throws IOException {
        List<Demo02CategoryDO> list = demo02CategoryService.getCategoryList(listReqVO);
        // Export Excel
        ExcelUtils.write(response, "Example classification.xls", "data", Demo02CategoryRespVO.class,
                BeanUtils.toBean(list, Demo02CategoryRespVO.class));
    }

}