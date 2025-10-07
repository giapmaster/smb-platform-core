package com.giaphd.core.smb.module.system.service.auth;

import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthLoginReqVO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthLoginRespVO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthRegisterReqVO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthResetPasswordReqVO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthSmsLoginReqVO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthSmsSendReqVO;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthSocialLoginReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.user.AdminUserDO;

import jakarta.validation.Valid;

/**
 * Management backend authentication Service interface
 *
 * Provide user login、The ability to log out
 *
 * @author Taro path source code
 */
public interface AdminAuthService {

    /**
     * Verify account + password。If passed, return to the user
     *
     * @param username account
     * @param password password
     * @return user
     */
    AdminUserDO authenticate(String username, String password);

    /**
     * accountLog in
     *
     * @param reqVO Login information
     * @return Login results
     */
    AuthLoginRespVO login(@Valid AuthLoginReqVO reqVO);

    /**
     * based on token Log out
     *
     * @param token token
     * @param logType Logout type
     */
    void logout(String token, Integer logType);

    /**
     * SMS verification code send
     *
     * @param reqVO Send a request
     */
    void sendSmsCode(AuthSmsSendReqVO reqVO);

    /**
     * SMS login
     *
     * @param reqVO Login information
     * @return Login results
     */
    AuthLoginRespVO smsLogin(AuthSmsLoginReqVO reqVO);

    /**
     * Social fast login, use code Authorization code
     *
     * @param reqVO Login information
     * @return Login results
     */
    AuthLoginRespVO socialLogin(@Valid AuthSocialLoginReqVO reqVO);

    /**
     * Refresh the access token
     *
     * @param refreshToken Refresh token
     * @return Login results
     */
    AuthLoginRespVO refreshToken(String refreshToken);

    /**
     * userNotebook
     *
     * @param createReqVO Notebookuser
     * @return Registration results
     */
    AuthLoginRespVO register(AuthRegisterReqVO createReqVO);

    /**
     * HeavySetpassword
     *
     * @param reqVO Verification code information
     */
    void resetPassword(AuthResetPasswordReqVO reqVO);

}
