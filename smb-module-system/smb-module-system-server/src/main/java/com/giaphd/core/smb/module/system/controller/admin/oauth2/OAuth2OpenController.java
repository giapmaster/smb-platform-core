package com.giaphd.core.smb.module.system.controller.admin.oauth2;

import static com.giaphd.core.smb.framework.common.exception.enums.GlobalErrorCodeConstants.BAD_REQUEST;
import static com.giaphd.core.smb.framework.common.exception.util.ServiceExceptionUtil.exception0;
import static com.giaphd.core.smb.framework.common.pojo.CommonResult.success;
import static com.giaphd.core.smb.framework.common.util.collection.CollectionUtils.convertList;
import static com.giaphd.core.smb.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.framework.common.util.http.HttpUtils;
import com.giaphd.core.smb.framework.common.util.json.JsonUtils;
import com.giaphd.core.smb.module.system.controller.admin.oauth2.vo.open.OAuth2OpenAccessTokenRespVO;
import com.giaphd.core.smb.module.system.controller.admin.oauth2.vo.open.OAuth2OpenAuthorizeInfoRespVO;
import com.giaphd.core.smb.module.system.controller.admin.oauth2.vo.open.OAuth2OpenCheckTokenRespVO;
import com.giaphd.core.smb.module.system.convert.oauth2.OAuth2OpenConvert;
import com.giaphd.core.smb.module.system.dal.dataobject.oauth2.OAuth2AccessTokenDO;
import com.giaphd.core.smb.module.system.dal.dataobject.oauth2.OAuth2ApproveDO;
import com.giaphd.core.smb.module.system.dal.dataobject.oauth2.OAuth2ClientDO;
import com.giaphd.core.smb.module.system.enums.oauth2.OAuth2GrantTypeEnum;
import com.giaphd.core.smb.module.system.service.oauth2.OAuth2ApproveService;
import com.giaphd.core.smb.module.system.service.oauth2.OAuth2ClientService;
import com.giaphd.core.smb.module.system.service.oauth2.OAuth2GrantService;
import com.giaphd.core.smb.module.system.service.oauth2.OAuth2TokenService;
import com.giaphd.core.smb.module.system.util.oauth2.OAuth2Utils;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

/**
 * Provided mainly to external applications to call
 *
 * Generally speaking, the management of the backend /system-api/* It is not provided directly to external applications. It is mainly because the data and interfaces that external applications can access are limited, and the management background is RBAC Can't control it well。
 * Referring to a large number of open platforms, they are all independent OpenAPI, corresponding to【This system】Just in Controller Newly built open Package, implementation /open-api/* Interface, then pass scope Take control。
 * In addition, if a company has multiple management backends, they client_id Generated access token There is no mutual communication, that is, it cannot access their systems. API Interfaces until two client_id Generate trust authorization。
 *
 * Consider【This system】What I don't want to do for the time being is too complicated, and by default, only get it access token After that, you can access【This system】Management backend /system-api/* All interfaces unless added manually scope control。
 * scope Example of usage, see {@link OAuth2UserController} kind
 *
 * @author Taro path source code
 */
@Tag(name = "Management backend - OAuth2.0 Authorization")
@RestController
@RequestMapping("/system/oauth2")
@Validated
@Slf4j
public class OAuth2OpenController {

    @Resource
    private OAuth2GrantService oauth2GrantService;
    @Resource
    private OAuth2ClientService oauth2ClientService;
    @Resource
    private OAuth2ApproveService oauth2ApproveService;
    @Resource
    private OAuth2TokenService oauth2TokenService;

    /**
     * correspond Spring Security OAuth of TokenEndpoint kindof postAccessToken method
     *
     * Authorizationcode authorization_code When in mode:code + redirectUri + state parameter
     * password password When in mode:username + password + scope parameter
     * refresh refresh_token When in mode:refreshToken parameter
     * Client client_credentials model:scope parameter
     * simplify implicit When in mode:Not supported
     *
     * Note that the default is required client_id + client_secret parameter
     */
    @PostMapping("/token")
    @PermitAll
    @Operation(summary = "Obtain an access token", description = "Suitable code Authorizationcodemodel,or implicit simplifymodel;exist sso.vue Single sign-on interface【Get】Call")
    @Parameters({
            @Parameter(name = "grant_type", required = true, description = "Authorizationkindtype", example = "code"),
            @Parameter(name = "code", description = "Authorizationscope", example = "userinfo.read"),
            @Parameter(name = "redirect_uri", description = "Redirect URI", example = "https://www.iocoder.cn"),
            @Parameter(name = "state", description = "state", example = "1"),
            @Parameter(name = "username", example = "tudou"),
            @Parameter(name = "password", example = "cai"), // Multiple separated using spaces
            @Parameter(name = "scope", example = "user_info"),
            @Parameter(name = "refresh_token", example = "123424233"),
    })
    @SuppressWarnings("EnhancedSwitchMigration")
    public CommonResult<OAuth2OpenAccessTokenRespVO> postAccessToken(HttpServletRequest request,
                                                                     @RequestParam("grant_type") String grantType,
                                                                     @RequestParam(value = "code", required = false) String code, // Authorizationcodemodel
                                                                     @RequestParam(value = "redirect_uri", required = false) String redirectUri, // Authorizationcodemodel
                                                                     @RequestParam(value = "state", required = false) String state, // Authorizationcodemodel
                                                                     @RequestParam(value = "username", required = false) String username, // passwordmodel
                                                                     @RequestParam(value = "password", required = false) String password, // passwordmodel
                                                                     @RequestParam(value = "scope", required = false) String scope, // passwordmodel
                                                                     @RequestParam(value = "refresh_token", required = false) String refreshToken) { // refreshmodel
        List<String> scopes = OAuth2Utils.buildScopes(scope);
        // 1.1 checkAuthorizationkindtype
        OAuth2GrantTypeEnum grantTypeEnum = OAuth2GrantTypeEnum.getByGrantType(grantType);
        if (grantTypeEnum == null) {
            throw exception0(BAD_REQUEST.getCode(), StrUtil.format("unknownAuthorizationkindtype({})", grantType));
        }
        if (grantTypeEnum == OAuth2GrantTypeEnum.IMPLICIT) {
            throw exception0(BAD_REQUEST.getCode(), "Token The interface does not support it implicit Authorizationmodel");
        }

        // 1.2 checkClient
        String[] clientIdAndSecret = obtainBasicAuthorization(request);
        OAuth2ClientDO client = oauth2ClientService.validOAuthClientFromCache(clientIdAndSecret[0], clientIdAndSecret[1],
                grantType, scopes, redirectUri);

        // 2. according toAuthorizationmodel,GetAccess Token
        OAuth2AccessTokenDO accessTokenDO;
        switch (grantTypeEnum) {
            case AUTHORIZATION_CODE:
                accessTokenDO = oauth2GrantService.grantAuthorizationCodeForAccessToken(client.getClientId(), code, redirectUri, state);
                break;
            case PASSWORD:
                accessTokenDO = oauth2GrantService.grantPassword(username, password, client.getClientId(), scopes);
                break;
            case CLIENT_CREDENTIALS:
                accessTokenDO = oauth2GrantService.grantClientCredentials(client.getClientId(), scopes);
                break;
            case REFRESH_TOKEN:
                accessTokenDO = oauth2GrantService.grantRefreshToken(refreshToken, client.getClientId());
                break;
            default:
                throw new IllegalArgumentException("unknownAuthorizationkindtype：" + grantType);
        }
        Assert.notNull(accessTokenDO, "The access token cannot be empty"); // Defensive inspection
        return success(OAuth2OpenConvert.INSTANCE.convert(accessTokenDO));
    }

    @DeleteMapping("/token")
    @PermitAll
    @Operation(summary = "Delete access token")
    @Parameter(name = "token", required = true, description = "Access Token", example = "biu")
    public CommonResult<Boolean> revokeToken(HttpServletRequest request,
                                             @RequestParam("token") String token) {
        // checkClient
        String[] clientIdAndSecret = obtainBasicAuthorization(request);
        OAuth2ClientDO client = oauth2ClientService.validOAuthClientFromCache(clientIdAndSecret[0], clientIdAndSecret[1],
                null, null, null);

        // Delete access token
        return success(oauth2GrantService.revokeToken(client.getClientId(), token));
    }

    /**
     * correspond Spring Security OAuth of CheckTokenEndpoint kindof checkToken method
     */
    @PostMapping("/check-token")
    @PermitAll
    @Operation(summary = "checkAccess Token")
    @Parameter(name = "token", required = true, description = "Access Token", example = "biu")
    public CommonResult<OAuth2OpenCheckTokenRespVO> checkToken(HttpServletRequest request,
                                                               @RequestParam("token") String token) {
        // checkClient
        String[] clientIdAndSecret = obtainBasicAuthorization(request);
        oauth2ClientService.validOAuthClientFromCache(clientIdAndSecret[0], clientIdAndSecret[1],
                null, null, null);

        // Verify token
        OAuth2AccessTokenDO accessTokenDO = oauth2TokenService.checkAccessToken(token);
        Assert.notNull(accessTokenDO, "The access token cannot be empty"); // Defensive inspection
        return success(OAuth2OpenConvert.INSTANCE.convert2(accessTokenDO));
    }

    /**
     * correspond Spring Security OAuth of AuthorizationEndpoint kindof authorize method
     */
    @GetMapping("/authorize")
    @Operation(summary = "getAuthorizationinformation", description = "Suitable code Authorizationcodemodel,or implicit simplifymodel;exist sso.vue Single sign-on interface【Get】Call")
    @Parameter(name = "clientId", required = true, description = "Clientserial number", example = "tudou")
    public CommonResult<OAuth2OpenAuthorizeInfoRespVO> authorize(@RequestParam("clientId") String clientId) {
        // 0. Verify that the user is logged in。pass Spring Security accomplish

        // 1. get Client Clientofinformation
        OAuth2ClientDO client = oauth2ClientService.validOAuthClientFromCache(clientId);
        // 2. getThe user hasAuthorizationofinformation
        List<OAuth2ApproveDO> approves = oauth2ApproveService.getApproveList(getLoginUserId(), getUserType(), clientId);
        // Splicing back
        return success(OAuth2OpenConvert.INSTANCE.convert(client, approves));
    }

    /**
     * correspond Spring Security OAuth of AuthorizationEndpoint kindof approveOrDeny method
     *
     * Scene 1:【automaticAuthorization autoApprove = true】
     *      Just entered sso.vue interface,CallThis interface, user history has been made to the applicationcorrespondofAuthorization,or OAuth2Client Support this scope ofautomaticAuthorization
     * Scene 2:【ManualAuthorization autoApprove = false】
     *      exist sso.vue Interface, user selects it scope Authorizationscope,CallThis interface,conductAuthorization。at this time,approved for true or false
     *
     * becauseforFront and back end separation,Axios Can't be very goodofdeal with 302 Redirect,soand Spring Security OAuth Slightly different,The result isRedirectof URL, the rest is left to the front-end to process
     */
    @PostMapping("/authorize")
    @Operation(summary = "ApplyAuthorization", description = "Suitable code Authorizationcodemodel,or implicit simplifymodel;exist sso.vue Single sign-on interface【submit】Call")
    @Parameters({
            @Parameter(name = "response_type", required = true, description = "responsekindtype", example = "code"),
            @Parameter(name = "client_id", required = true, description = "Clientserial number", example = "tudou"),
            @Parameter(name = "scope", description = "Authorizationscope", example = "userinfo.read"), // use Map<String, Boolean> Format,Spring MVC temporarilyhourNot supportedthisIs itcatchreceiveparameter
            @Parameter(name = "redirect_uri", required = true, description = "Redirect URI", example = "https://www.iocoder.cn"),
            @Parameter(name = "auto_approve", required = true, description = "Whether the user accepts it", example = "true"),
            @Parameter(name = "state", example = "1")
    })
    public CommonResult<String> approveOrDeny(@RequestParam("response_type") String responseType,
                                              @RequestParam("client_id") String clientId,
                                              @RequestParam(value = "scope", required = false) String scope,
                                              @RequestParam("redirect_uri") String redirectUri,
                                              @RequestParam(value = "auto_approve") Boolean autoApprove,
                                              @RequestParam(value = "state", required = false) String state) {
        @SuppressWarnings("unchecked")
        Map<String, Boolean> scopes = JsonUtils.parseObject(scope, Map.class);
        scopes = ObjectUtil.defaultIfNull(scopes, Collections.emptyMap());
        // 0. Verify that the user is logged in。pass Spring Security accomplish

        // 1.1 check responseType Is it satisfied code or token value
        OAuth2GrantTypeEnum grantTypeEnum = getGrantTypeEnum(responseType);
        // 1.2 check redirectUri RedirectIs the domain name legal? + check scope whetherexist Client AuthorizationscopeInside
        OAuth2ClientDO client = oauth2ClientService.validOAuthClientFromCache(clientId, null,
                grantTypeEnum.getGrantType(), scopes.keySet(), redirectUri);

        // 2.1 Assumptions approved for null, it means it is scene one
        if (Boolean.TRUE.equals(autoApprove)) {
            // ifnoneLawautomaticAuthorizationpass,Return empty url, the front end does not jump
            if (!oauth2ApproveService.checkForPreApproval(getLoginUserId(), getUserType(), clientId, scopes.keySet())) {
                return success(null);
            }
        } else { // 2.2 Assumptions approved No null, it means scenario 2
            // If the calculation does notpass,Then jump to an error link
            if (!oauth2ApproveService.updateAfterApproval(getLoginUserId(), getUserType(), clientId, scopes)) {
                return success(OAuth2Utils.buildUnsuccessfulRedirect(redirectUri, responseType, state,
                        "access_denied", "User denied access"));
            }
        }

        // 3.1 in the case of code Authorizationcodemodel,Distribute code Authorizationcode,andRedirect
        List<String> approveScopes = convertList(scopes.entrySet(), Map.Entry::getKey, Map.Entry::getValue);
        if (grantTypeEnum == OAuth2GrantTypeEnum.AUTHORIZATION_CODE) {
            return success(getAuthorizationCodeRedirect(getLoginUserId(), client, approveScopes, redirectUri, state));
        }
        // 3.2 in the case of token Yes implicit simplifymodel,Send accessToken Access Token,andRedirect
        return success(getImplicitGrantRedirect(getLoginUserId(), client, approveScopes, redirectUri, state));
    }

    private static OAuth2GrantTypeEnum getGrantTypeEnum(String responseType) {
        if (StrUtil.equals(responseType, "code")) {
            return OAuth2GrantTypeEnum.AUTHORIZATION_CODE;
        }
        if (StrUtil.equalsAny(responseType, "token")) {
            return OAuth2GrantTypeEnum.IMPLICIT;
        }
        throw exception0(BAD_REQUEST.getCode(), "response_type parametervalueOnly allowed code and token");
    }

    private String getImplicitGrantRedirect(Long userId, OAuth2ClientDO client,
                                            List<String> scopes, String redirectUri, String state) {
        // 1. create access token Access Token
        OAuth2AccessTokenDO accessTokenDO = oauth2GrantService.grantImplicit(userId, getUserType(), client.getClientId(), scopes);
        Assert.notNull(accessTokenDO, "The access token cannot be empty"); // Defensive inspection
        // 2. SplicingRedirectof URL
        // noinspection unchecked
        return OAuth2Utils.buildImplicitRedirectUri(redirectUri, accessTokenDO.getAccessToken(), state, accessTokenDO.getExpiresTime(),
                scopes, JsonUtils.parseObject(client.getAdditionalInformation(), Map.class));
    }

    private String getAuthorizationCodeRedirect(Long userId, OAuth2ClientDO client,
                                                List<String> scopes, String redirectUri, String state) {
        // 1. create code Authorizationcode
        String authorizationCode = oauth2GrantService.grantAuthorizationCodeForCode(userId, getUserType(), client.getClientId(), scopes,
                redirectUri, state);
        // 2. SplicingRedirectof URL
        return OAuth2Utils.buildAuthorizationCodeRedirectUri(redirectUri, authorizationCode, state);
    }

    private Integer getUserType() {
        return UserTypeEnum.ADMIN.getValue();
    }

    private String[] obtainBasicAuthorization(HttpServletRequest request) {
        String[] clientIdAndSecret = HttpUtils.obtainBasicAuthorization(request);
        if (ArrayUtil.isEmpty(clientIdAndSecret) || clientIdAndSecret.length != 2) {
            throw exception0(BAD_REQUEST.getCode(), "client_id or client_secret Not delivered correctly");
        }
        return clientIdAndSecret;
    }

}
