package com.giaphd.core.smb.module.system.service.social;

import java.util.List;

import com.giaphd.core.smb.framework.common.exception.ServiceException;
import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.api.social.dto.SocialUserBindReqDTO;
import com.giaphd.core.smb.module.system.api.social.dto.SocialUserRespDTO;
import com.giaphd.core.smb.module.system.controller.admin.socail.vo.user.SocialUserPageReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.social.SocialUserDO;
import com.giaphd.core.smb.module.system.enums.social.SocialTypeEnum;

import jakarta.validation.Valid;

/**
 * Social users Service Interface, such as authorized login for social platforms
 *
 * @author Taro path source code
 */
public interface SocialUserService {

    /**
     * Obtain a designated userofSocial usersList
     *
     * @param userId   User number
     * @param userType User Type
     * @return Social usersList
     */
    List<SocialUserDO> getSocialUserList(Long userId, Integer userType);

    /**
     * tieCertainlySocial users
     *
     * @param reqDTO Binding information
     * @return Social users openid
     */
    String bindSocialUser(@Valid SocialUserBindReqDTO reqDTO);

    /**
     * CanceltieCertainlySocial users
     *
     * @param userId User number
     * @param userType CompleteBureauUser Type
     * @param socialType Types of social platforms {@link SocialTypeEnum}
     * @param openid Social platform openid
     */
    void unbindSocialUser(Long userId, Integer userType, Integer socialType, String openid);

    /**
     * getSocial users，based on userId
     *
     * @param userType User Type
     * @param userId User number
     * @param socialType Types of social platforms
     * @return Social users
     */
    SocialUserRespDTO getSocialUserByUserId(Integer userType, Long userId, Integer socialType);

    /**
     * getSocial users
     *
     * If the authentication information is incorrect, it will also be thrown {@link ServiceException} Business exception
     *
     * @param userType User Type
     * @param socialType Types of social platforms
     * @param code Authorization code
     * @param state state
     * @return Social users
     */
    SocialUserRespDTO getSocialUserByCode(Integer userType, Integer socialType, String code, String state);

    // ==================== Social users CRUD ====================

    /**
     * getSocial users
     *
     * @param id serial number
     * @return Social users
     */
    SocialUserDO getSocialUser(Long id);

    /**
     * getSocial usersPagination
     *
     * @param pageReqVO Pagination query
     * @return Social usersPagination
     */
    PageResult<SocialUserDO> getSocialUserPage(SocialUserPageReqVO pageReqVO);

}
