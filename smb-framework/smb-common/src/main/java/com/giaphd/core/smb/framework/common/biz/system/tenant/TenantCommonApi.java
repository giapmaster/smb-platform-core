package com.giaphd.core.smb.framework.common.biz.system.tenant;

import com.giaphd.core.smb.framework.common.enums.RpcConstants;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = RpcConstants.SYSTEM_NAME)
@Tag(name = "RPC – Tenant service")
public interface TenantCommonApi {

    String PREFIX = RpcConstants.SYSTEM_PREFIX + "/tenant";

    @GetMapping(PREFIX + "/id-list")
    @Operation(summary = "Obtain all tenant ids")
    CommonResult<List<Long>> getTenantIdList();

    @GetMapping(PREFIX + "/valid")
    @Operation(summary = "Check whether tenant exists and is active")
    @Parameter(name = "id", description = "Tenant id", required = true, example = "1024")
    CommonResult<Boolean> validTenant(@RequestParam("id") Long id);

}

