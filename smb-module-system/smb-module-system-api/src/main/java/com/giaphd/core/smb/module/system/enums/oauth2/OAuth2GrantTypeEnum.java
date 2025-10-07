package com.giaphd.core.smb.module.system.enums.oauth2;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * OAuth2 Enumeration of authorization types (modes)
 *
 * @author Taro path source code
 */
@AllArgsConstructor
@Getter
public enum OAuth2GrantTypeEnum {

    PASSWORD("password"), // Password mode
    AUTHORIZATION_CODE("authorization_code"), // Authorization code mode
    IMPLICIT("implicit"), // Simplified mode
    CLIENT_CREDENTIALS("client_credentials"), // Client Mode
    REFRESH_TOKEN("refresh_token"), // Refresh mode
    ;

    private final String grantType;

    public static OAuth2GrantTypeEnum getByGrantType(String grantType) {
        return ArrayUtil.firstMatch(o -> o.getGrantType().equals(grantType), values());
    }

}
