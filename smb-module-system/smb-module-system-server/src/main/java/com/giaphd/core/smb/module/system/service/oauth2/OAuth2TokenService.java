package com.giaphd.core.smb.module.system.service.oauth2;

import java.util.List;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.controller.admin.oauth2.vo.token.OAuth2AccessTokenPageReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.oauth2.OAuth2AccessTokenDO;

/**
 * OAuth2.0 Token Service interface
 *
 * From the functional point of view, and Spring Security OAuth of DefaultTokenServices + JdbcTokenStore ofFunction，supplyAccess Token、Refresh tokenofoperate
 *
 * @author Taro path source code
 */
public interface OAuth2TokenService {

    /**
     * Create an access token
     * Notice：In this process，meetingBagIncludecreateRefresh tokenofcreate
     *
     * refer to DefaultTokenServices of createAccessToken method
     *
     * @param userId User number
     * @param userType User Type
     * @param clientId Client number
     * @param scopes Scope of authorization
     * @return Access Tokenofinformation
     */
    OAuth2AccessTokenDO createAccessToken(Long userId, Integer userType, String clientId, List<String> scopes);

    /**
     * Refresh the access token
     *
     * refer to DefaultTokenServices of refreshAccessToken method
     *
     * @param refreshToken Refresh token
     * @param clientId Client number
     * @return Access Tokenofinformation
     */
    OAuth2AccessTokenDO refreshAccessToken(String refreshToken, String clientId);

    /**
     * Obtain an access token
     *
     * refer to DefaultTokenServices of getAccessToken method
     *
     * @param accessToken Access Token
     * @return Access Tokenofinformation
     */
    OAuth2AccessTokenDO getAccessToken(String accessToken);

    /**
     * checkAccess Token
     *
     * @param accessToken Access Token
     * @return Access Tokenofinformation
     */
    OAuth2AccessTokenDO checkAccessToken(String accessToken);

    /**
     * shiftremoveAccess Token
     * Notice：In this process，meetingshiftremoveMutuallycloseofRefresh token
     *
     * refer to DefaultTokenServices of revokeToken method
     *
     * @param accessToken Refresh token
     * @return Access Tokenofinformation
     */
    OAuth2AccessTokenDO removeAccessToken(String accessToken);

    /**
     * Obtain an access tokenPagination
     *
     * @param reqVO ask
     * @return Access TokenPagination
     */
    PageResult<OAuth2AccessTokenDO> getAccessTokenPage(OAuth2AccessTokenPageReqVO reqVO);

}
