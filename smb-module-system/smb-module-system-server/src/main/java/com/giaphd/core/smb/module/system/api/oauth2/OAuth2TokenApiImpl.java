package com.giaphd.core.smb.module.system.api.oauth2;

import static com.giaphd.core.smb.framework.common.pojo.CommonResult.success;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import com.giaphd.core.smb.framework.common.biz.system.oauth2.OAuth2TokenCommonApi;
import com.giaphd.core.smb.framework.common.biz.system.oauth2.dto.OAuth2AccessTokenCheckRespDTO;
import com.giaphd.core.smb.framework.common.biz.system.oauth2.dto.OAuth2AccessTokenCreateReqDTO;
import com.giaphd.core.smb.framework.common.biz.system.oauth2.dto.OAuth2AccessTokenRespDTO;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.giaphd.core.smb.module.system.dal.dataobject.oauth2.OAuth2AccessTokenDO;
import com.giaphd.core.smb.module.system.service.oauth2.OAuth2TokenService;

import jakarta.annotation.Resource;

@RestController // supply RESTful API Interface, give Feign Call
@Validated
public class OAuth2TokenApiImpl implements OAuth2TokenCommonApi {

    @Resource
    private OAuth2TokenService oauth2TokenService;

    @Override
    public CommonResult<OAuth2AccessTokenRespDTO> createAccessToken(OAuth2AccessTokenCreateReqDTO reqDTO) {
        OAuth2AccessTokenDO accessTokenDO = oauth2TokenService.createAccessToken(
                reqDTO.getUserId(), reqDTO.getUserType(), reqDTO.getClientId(), reqDTO.getScopes());
        return success(BeanUtils.toBean(accessTokenDO, OAuth2AccessTokenRespDTO.class));
    }

    @Override
    @TenantIgnore // When verifying the access token, there is no need to pass the tenant number; it mainly solves the scenario of uploading files, and the front-end will not pass it. tenant-id
    public CommonResult<OAuth2AccessTokenCheckRespDTO> checkAccessToken(String accessToken) {
        OAuth2AccessTokenDO accessTokenDO = oauth2TokenService.checkAccessToken(accessToken);
        return success(BeanUtils.toBean(accessTokenDO, OAuth2AccessTokenCheckRespDTO.class));
    }

    @Override
    public CommonResult<OAuth2AccessTokenRespDTO> removeAccessToken(String accessToken) {
        OAuth2AccessTokenDO accessTokenDO = oauth2TokenService.removeAccessToken(accessToken);
        return success(BeanUtils.toBean(accessTokenDO, OAuth2AccessTokenRespDTO.class));
    }

    @Override
    public CommonResult<OAuth2AccessTokenRespDTO> refreshAccessToken(String refreshToken, String clientId) {
        OAuth2AccessTokenDO accessTokenDO = oauth2TokenService.refreshAccessToken(refreshToken, clientId);
        return success(BeanUtils.toBean(accessTokenDO, OAuth2AccessTokenRespDTO.class));
    }

}
