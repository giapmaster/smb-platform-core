package com.giaphd.core.smb.framework.common.biz.system.permission;

import com.giaphd.core.smb.framework.common.biz.system.permission.dto.DeptDataPermissionRespDTO;
import com.giaphd.core.smb.framework.common.enums.RpcConstants;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = RpcConstants.SYSTEM_NAME, primary = false)
@Tag(name = "RPC – Permission service")
public interface PermissionCommonApi {

    String PREFIX = RpcConstants.SYSTEM_PREFIX + "/permission";

    @GetMapping(PREFIX + "/has-any-permissions")
    @Operation(summary = "Determine whether the user owns any of the specified permissions")
    @Parameters({
            @Parameter(name = "userId", description = "User id", example = "1", required = true),
            @Parameter(name = "permissions", description = "Comma separated permission list", example = "read,write", required = true)
    })
    CommonResult<Boolean> hasAnyPermissions(@RequestParam("userId") Long userId,
                                            @RequestParam("permissions") String... permissions);

    @GetMapping(PREFIX + "/has-any-roles")
    @Operation(summary = "Determine whether the user owns any of the specified roles")
    @Parameters({
            @Parameter(name = "userId", description = "User id", example = "1", required = true),
            @Parameter(name = "roles", description = "Role identifiers", example = "admin", required = true)
    })
    CommonResult<Boolean> hasAnyRoles(@RequestParam("userId") Long userId,
                                      @RequestParam("roles") String... roles);

    @GetMapping(PREFIX + "/get-dept-data-permission")
    @Operation(summary = "Fetch department data permission for the user")
    @Parameter(name = "userId", description = "User id", example = "2", required = true)
    CommonResult<DeptDataPermissionRespDTO> getDeptDataPermission(@RequestParam("userId") Long userId);

}

