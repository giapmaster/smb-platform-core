package com.giaphd.core.smb.module.system.service.oauth2;

import java.util.List;

import com.giaphd.core.smb.module.system.dal.dataobject.oauth2.OAuth2AccessTokenDO;

/**
 * OAuth2 Grant Service interface
 *
 * From the functional point of view, and Spring Security OAuth of TokenGranter ofFunction，supplyAccess Token、Refresh tokenofoperate
 *
 * Willsincebodyof AdminUser User, authorized to third-party applications, adopt OAuth2.0 ofAssociateDiscussion。
 *
 * Question: Why do you also follow this process as a third-party application?
 * Reply: Of course, you can do this, password model。Considering that most developers cannot use this feature,OAuth2.0 After all, there is a certain learning cost, so this method has not been adopted yet.。
 *
 * @author Taro path source code
 */
public interface OAuth2GrantService {

    /**
     * simplechangemodel
     *
     * correspond Spring Security OAuth2 of ImplicitTokenGranter Function
     *
     * @param userId User number
     * @param userType User Type
     * @param clientId Client number
     * @param scopes Scope of authorization
     * @return Access Token
     */
    OAuth2AccessTokenDO grantImplicit(Long userId, Integer userType,
                                      String clientId, List<String> scopes);

    /**
     * Authorization codemodel，Phase 1，get code Authorization code
     *
     * correspond Spring Security OAuth2 of AuthorizationEndpoint of generateCode method
     *
     * @param userId User number
     * @param userType User Type
     * @param clientId Client number
     * @param scopes Scope of authorization
     * @param redirectUri Redirect URI
     * @param state state
     * @return Authorization code
     */
    String grantAuthorizationCodeForCode(Long userId, Integer userType,
                                         String clientId, List<String> scopes,
                                         String redirectUri, String state);

    /**
     * Authorization codemodel，Phase 2，get accessToken Access Token
     *
     * correspond Spring Security OAuth2 of AuthorizationCodeTokenGranter Function
     *
     * @param clientId Client number
     * @param code Authorization code
     * @param redirectUri Redirect URI
     * @param state state
     * @return Access Token
     */
    OAuth2AccessTokenDO grantAuthorizationCodeForAccessToken(String clientId, String code,
                                                             String redirectUri, String state);

    /**
     * passwordmodel
     *
     * correspond Spring Security OAuth2 of ResourceOwnerPasswordTokenGranter Function
     *
     * @param username account
     * @param password password
     * @param clientId Client number
     * @param scopes Scope of authorization
     * @return Access Token
     */
    OAuth2AccessTokenDO grantPassword(String username, String password,
                                      String clientId, List<String> scopes);

    /**
     * brushnewmodel
     *
     * correspond Spring Security OAuth2 of ResourceOwnerPasswordTokenGranter Function
     *
     * @param refreshToken Refresh token
     * @param clientId Client number
     * @return Access Token
     */
    OAuth2AccessTokenDO grantRefreshToken(String refreshToken, String clientId);

    /**
     * Clientmodel
     *
     * correspond Spring Security OAuth2 of ClientCredentialsTokenGranter Function
     *
     * @param clientId Client number
     * @param scopes Scope of authorization
     * @return Access Token
     */
    OAuth2AccessTokenDO grantClientCredentials(String clientId, List<String> scopes);

    /**
     * shiftremoveAccess Token
     *
     * correspond Spring Security OAuth2 of ConsumerTokenServices of revokeToken method
     *
     * @param accessToken Access Token
     * @param clientId Client number
     * @return Whether to remove it to
     */
    boolean revokeToken(String clientId, String accessToken);

}
