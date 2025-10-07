package com.giaphd.core.smb.framework.common.biz.system.oauth2;

import com.giaphd.core.smb.framework.common.enums.RpcConstants;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.framework.common.biz.system.oauth2.dto.OAuth2AccessTokenCheckRespDTO;
import com.giaphd.core.smb.framework.common.biz.system.oauth2.dto.OAuth2AccessTokenCreateReqDTO;
import com.giaphd.core.smb.framework.common.biz.system.oauth2.dto.OAuth2AccessTokenRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = RpcConstants.SYSTEM_NAME)
@Tag(name = "RPC – OAuth2 token service")
public interface OAuth2TokenCommonApi {

    String PREFIX = RpcConstants.SYSTEM_PREFIX + "/oauth2/token";

    /**
     * Absolute URL used by gateway filters to validate tokens.
     */
    @SuppressWarnings("HttpUrlsUsage")
    String URL_CHECK = "http://" + RpcConstants.SYSTEM_NAME + PREFIX + "/check";

    @PostMapping(PREFIX + "/create")
    @Operation(summary = "Create access token")
    CommonResult<OAuth2AccessTokenRespDTO> createAccessToken(@Valid @RequestBody OAuth2AccessTokenCreateReqDTO reqDTO);

    @GetMapping(PREFIX + "/check")
    @Operation(summary = "Validate access token")
    @Parameter(name = "accessToken", description = "Access token", required = true, example = "tudou")
    CommonResult<OAuth2AccessTokenCheckRespDTO> checkAccessToken(@RequestParam("accessToken") String accessToken);

    @DeleteMapping(PREFIX + "/remove")
    @Operation(summary = "Remove access token")
    @Parameter(name = "accessToken", description = "Access token", required = true, example = "tudou")
    CommonResult<OAuth2AccessTokenRespDTO> removeAccessToken(@RequestParam("accessToken") String accessToken);

    @PutMapping(PREFIX + "/refresh")
    @Operation(summary = "Refresh access token")
    @Parameters({
        @Parameter(name = "refreshToken", description = "Refresh token", required = true, example = "haha"),
        @Parameter(name = "clientId", description = "OAuth2 client id", required = true, example = "yudaoyuanma")
    })
    CommonResult<OAuth2AccessTokenRespDTO> refreshAccessToken(@RequestParam("refreshToken") String refreshToken,
                                                              @RequestParam("clientId") String clientId);

}

