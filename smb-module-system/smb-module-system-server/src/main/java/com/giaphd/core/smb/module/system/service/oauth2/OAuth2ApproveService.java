package com.giaphd.core.smb.module.system.service.oauth2;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import com.giaphd.core.smb.module.system.dal.dataobject.oauth2.OAuth2ApproveDO;

/**
 * OAuth2 approve Service interface
 *
 * From the functional point of view, and Spring Security OAuth of ApprovalStoreUserApprovalHandler ofFunction，rememberrecorduseragainstSpecifyClientofAuthorization，Reduce manual determination。
 *
 * @author Taro path source code
 */
public interface OAuth2ApproveService {

    /**
     * Obtain a designated user，againstSpecifyClientofSpecifyAuthorization，Whether it is passed
     *
     * refer to ApprovalStoreUserApprovalHandler of checkForPreApproval method
     *
     * @param userId User number
     * @param userType User Type
     * @param clientId Client number
     * @param requestedScopes Scope of authorization
     * @return Is it authorized to pass
     */
    boolean checkForPreApproval(Long userId, Integer userType, String clientId, Collection<String> requestedScopes);

    /**
     * existuserhairriseapprovehour，based on scopes ofselectitem，Calculate whether it is finally passed
     *
     * @param userId User number
     * @param userType User Type
     * @param clientId Client number
     * @param requestedScopes Scope of authorization
     * @return Is it authorized to pass
     */
    boolean updateAfterApproval(Long userId, Integer userType, String clientId, Map<String, Boolean> requestedScopes);

    /**
     * Get usersofapproveList，RowremovealreadyPassExpectof
     *
     * @param userId User number
     * @param userType User Type
     * @param clientId Client number
     * @return Is it authorized to pass
     */
    List<OAuth2ApproveDO> getApproveList(Long userId, Integer userType, String clientId);

}
