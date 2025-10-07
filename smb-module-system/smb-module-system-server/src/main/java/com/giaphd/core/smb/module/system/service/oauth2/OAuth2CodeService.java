package com.giaphd.core.smb.module.system.service.oauth2;

import java.util.List;

import com.giaphd.core.smb.module.system.dal.dataobject.oauth2.OAuth2CodeDO;

/**
 * OAuth2.0 Authorization code Service interface
 *
 * From the functional point of view, and Spring Security OAuth of JdbcAuthorizationCodeServices ofFunction，supplyAuthorization codeofoperate
 *
 * @author Taro path source code
 */
public interface OAuth2CodeService {

    /**
     * createAuthorization code
     *
     * refer to JdbcAuthorizationCodeServices of createAuthorizationCode method
     *
     * @param userId User number
     * @param userType User Type
     * @param clientId Client number
     * @param scopes Scope of authorization
     * @param redirectUri Redirect URI
     * @param state state
     * @return Authorization codeofinformation
     */
    OAuth2CodeDO createAuthorizationCode(Long userId, Integer userType, String clientId,
                                         List<String> scopes, String redirectUri, String state);

    /**
     * useAuthorization code
     *
     * @param code Authorization code
     */
    OAuth2CodeDO consumeAuthorizationCode(String code);

}
