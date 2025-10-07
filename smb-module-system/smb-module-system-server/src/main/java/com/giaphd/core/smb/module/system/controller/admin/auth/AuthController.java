package com.giaphd.core.smb.module.system.controller.admin.auth;

import static com.giaphd.core.smb.framework.common.pojo.CommonResult.success;
import static com.giaphd.core.smb.framework.common.util.collection.CollectionUtils.convertSet;
import static com.giaphd.core.smb.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

import java.util.Collections;
import java.util.List;
import java.util.Set;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.framework.security.config.SecurityProperties;
import com.giaphd.core.smb.framework.security.core.util.SecurityFrameworkUtils;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthLoginReqVO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthLoginRespVO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthPermissionInfoRespVO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthRegisterReqVO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthResetPasswordReqVO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthSmsLoginReqVO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthSmsSendReqVO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthSocialLoginReqVO;
import com.giaphd.core.smb.module.system.convert.auth.AuthConvert;
import com.giaphd.core.smb.module.system.dal.dataobject.permission.MenuDO;
import com.giaphd.core.smb.module.system.dal.dataobject.permission.RoleDO;
import com.giaphd.core.smb.module.system.dal.dataobject.user.AdminUserDO;
import com.giaphd.core.smb.module.system.enums.logger.LoginLogTypeEnum;
import com.giaphd.core.smb.module.system.service.auth.AdminAuthService;
import com.giaphd.core.smb.module.system.service.permission.MenuService;
import com.giaphd.core.smb.module.system.service.permission.PermissionService;
import com.giaphd.core.smb.module.system.service.permission.RoleService;
import com.giaphd.core.smb.module.system.service.social.SocialClientService;
import com.giaphd.core.smb.module.system.service.user.AdminUserService;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "Management backend - Certification")
@RestController
@RequestMapping("/system/auth")
@Validated
@Slf4j
public class AuthController {

    @Resource
    private AdminAuthService authService;
    @Resource
    private AdminUserService userService;
    @Resource
    private RoleService roleService;
    @Resource
    private MenuService menuService;
    @Resource
    private PermissionService permissionService;
    @Resource
    private SocialClientService socialClientService;

    @Resource
    private SecurityProperties securityProperties;

    @PostMapping("/login")
    @PermitAll
    @Operation(summary = "Log in with your account password")
    public CommonResult<AuthLoginRespVO> login(@RequestBody @Valid AuthLoginReqVO reqVO) {
        return success(authService.login(reqVO));
    }

    @PostMapping("/logout")
    @PermitAll
    @Operation(summary = "Log out of the system")
    public CommonResult<Boolean> logout(HttpServletRequest request) {
        String token = SecurityFrameworkUtils.obtainAuthorization(request,
                securityProperties.getTokenHeader(), securityProperties.getTokenParameter());
        if (StrUtil.isNotBlank(token)) {
            authService.logout(token, LoginLogTypeEnum.LOGOUT_SELF.getType());
        }
        return success(true);
    }

    @PostMapping("/refresh-token")
    @PermitAll
    @Operation(summary = "Refresh token")
    @Parameter(name = "refreshToken", description = "Refresh token", required = true)
    public CommonResult<AuthLoginRespVO> refreshToken(@RequestParam("refreshToken") String refreshToken) {
        return success(authService.refreshToken(refreshToken));
    }

    @GetMapping("/get-permission-info")
    @Operation(summary = "Obtain permission information of logged in user")
    public CommonResult<AuthPermissionInfoRespVO> getPermissionInfo() {
        // 1.1 Obtain user information
        AdminUserDO user = userService.getUser(getLoginUserId());
        if (user == null) {
            return success(null);
        }

        // 1.2 Get a list of roles
        Set<Long> roleIds = permissionService.getUserRoleIdListByUserId(getLoginUserId());
        if (CollUtil.isEmpty(roleIds)) {
            return success(AuthConvert.INSTANCE.convert(user, Collections.emptyList(), Collections.emptyList()));
        }
        List<RoleDO> roles = roleService.getRoleList(roleIds);
        roles.removeIf(role -> !CommonStatusEnum.ENABLE.getStatus().equals(role.getStatus())); // Remove disabled roles

        // 1.3 Get a menu list
        Set<Long> menuIds = permissionService.getRoleMenuListByRoleId(convertSet(roles, RoleDO::getId));
        List<MenuDO> menuList = menuService.getMenuList(menuIds);
        menuList = menuService.filterDisableMenus(menuList);

        // 2. Splicing result returns
        return success(AuthConvert.INSTANCE.convert(user, roles, menuList));
    }

    @PostMapping("/register")
    @PermitAll
    @Operation(summary = "Registered User")
    public CommonResult<AuthLoginRespVO> register(@RequestBody @Valid AuthRegisterReqVO registerReqVO) {
        return success(authService.register(registerReqVO));
    }

    // ========== SMS login related ==========

    @PostMapping("/sms-login")
    @PermitAll
    @Operation(summary = "Log in using SMS verification code")
    // Current limit can be enabled on demand:https://github.com/YunaiV/ruoyi-vue-pro/issues/851
    // @RateLimiter(time = 60, count = 6, keyResolver = ExpressionRateLimiterKeyResolver.class, keyArg = "#reqVO.mobile")
    public CommonResult<AuthLoginRespVO> smsLogin(@RequestBody @Valid AuthSmsLoginReqVO reqVO) {
        return success(authService.smsLogin(reqVO));
    }

    @PostMapping("/send-sms-code")
    @PermitAll
    @Operation(summary = "Send mobile phone verification code")
    public CommonResult<Boolean> sendLoginSmsCode(@RequestBody @Valid AuthSmsSendReqVO reqVO) {
        authService.sendSmsCode(reqVO);
        return success(true);
    }

    @PostMapping("/reset-password")
    @PermitAll
    @Operation(summary = "Reset password")
    public CommonResult<Boolean> resetPassword(@RequestBody @Valid AuthResetPasswordReqVO reqVO) {
        authService.resetPassword(reqVO);
        return success(true);
    }

    // ========== Social login related ==========

    @GetMapping("/social-auth-redirect")
    @PermitAll
    @Operation(summary = "Social authorization jump")
    @Parameters({
            @Parameter(name = "type", description = "Social Type", required = true),
            @Parameter(name = "redirectUri", description = "Callback path")
    })
    public CommonResult<String> socialLogin(@RequestParam("type") Integer type,
                                            @RequestParam("redirectUri") String redirectUri) {
        return success(socialClientService.getAuthorizeUrl(
                type, UserTypeEnum.ADMIN.getValue(), redirectUri));
    }

    @PostMapping("/social-login")
    @PermitAll
    @Operation(summary = "Social fast login, use code Authorization code", description = "Suitable for users who are not logged in, but the social account has been bound to users")
    public CommonResult<AuthLoginRespVO> socialQuickLogin(@RequestBody @Valid AuthSocialLoginReqVO reqVO) {
        return success(authService.socialLogin(reqVO));
    }

}
