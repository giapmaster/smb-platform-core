package com.giaphd.core.smb.module.system.service.oauth2;

import java.util.Collection;
import java.util.List;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.controller.admin.oauth2.vo.client.OAuth2ClientPageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.oauth2.vo.client.OAuth2ClientSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.oauth2.OAuth2ClientDO;

import jakarta.validation.Valid;

/**
 * OAuth2.0 Client Service interface
 *
 * From the functional point of view, and JdbcClientDetailsService function to provide client operation
 *
 * @author Taro path source code
 */
public interface OAuth2ClientService {

    /**
     * create OAuth2 Client
     *
     * @param createReqVO createinformation
     * @return serial number
     */
    Long createOAuth2Client(@Valid OAuth2ClientSaveReqVO createReqVO);

    /**
     * renew OAuth2 Client
     *
     * @param updateReqVO renewinformation
     */
    void updateOAuth2Client(@Valid OAuth2ClientSaveReqVO updateReqVO);

    /**
     * delete OAuth2 Client
     *
     * @param id serial number
     */
    void deleteOAuth2Client(Long id);

    /**
     * batchdelete OAuth2 Client
     *
     * @param ids serial numberArray
     */
    void deleteOAuth2ClientList(List<Long> ids);

    /**
     * get OAuth2 Client
     *
     * @param id serial number
     * @return OAuth2 Client
     */
    OAuth2ClientDO getOAuth2Client(Long id);

    /**
     * get OAuth2 Client，From cache
     *
     * @param clientId Clientserial number
     * @return OAuth2 Client
     */
    OAuth2ClientDO getOAuth2ClientFromCache(String clientId);

    /**
     * get OAuth2 ClientPagination
     *
     * @param pageReqVO Pagination query
     * @return OAuth2 ClientPagination
     */
    PageResult<OAuth2ClientDO> getOAuth2ClientPage(OAuth2ClientPageReqVO pageReqVO);

    /**
     * From cache，checkClientwhethercombineLaw
     *
     * @return Client
     */
    default OAuth2ClientDO validOAuthClientFromCache(String clientId) {
        return validOAuthClientFromCache(clientId, null, null, null, null);
    }

    /**
     * From cache，checkClientwhethercombineLaw
     *
     * When not empty, check
     *
     * @param clientId Clientserial number
     * @param clientSecret ClientKey
     * @param authorizedGrantType Authorization method
     * @param scopes Scope of authorization
     * @param redirectUri Redirect address
     * @return Client
     */
    OAuth2ClientDO validOAuthClientFromCache(String clientId, String clientSecret, String authorizedGrantType,
                                             Collection<String> scopes, String redirectUri);

}
