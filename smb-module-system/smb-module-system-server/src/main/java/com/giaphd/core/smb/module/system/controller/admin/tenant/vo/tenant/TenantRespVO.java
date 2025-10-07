package com.giaphd.core.smb.module.system.controller.admin.tenant.vo.tenant;

import java.time.LocalDateTime;
import java.util.List;

import com.giaphd.core.smb.framework.excel.core.annotations.DictFormat;
import com.giaphd.core.smb.framework.excel.core.convert.DictConvert;
import com.giaphd.core.smb.module.system.enums.DictTypeConstants;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Management backend - Tenant Response VO")
@Data
@ExcelIgnoreUnannotated
public class TenantRespVO {

    @Schema(description = "Tenantserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("Tenantserial number")
    private Long id;

    @Schema(description = "Tenantname", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro tray")
    @ExcelProperty("Tenantname")
    private String name;

    @Schema(description = "Contact", requiredMode = Schema.RequiredMode.REQUIRED, example = "taro")
    @ExcelProperty("Contact")
    private String contactName;

    @Schema(description = "Contact your phone", example = "15601691300")
    @ExcelProperty("Contact your phone")
    private String contactMobile;

    @Schema(description = "Tenantstate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "state", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.COMMON_STATUS)
    private Integer status;

    @Schema(description = "Bind the domain name array", example = "https://www.iocoder.cn")
    private List<String> websites;

    @Schema(description = "TenantPackage number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long packageId;

    @Schema(description = "Expiration time", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime expireTime;

    @Schema(description = "Number of accounts", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Integer accountCount;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Creation time")
    private LocalDateTime createTime;

}
