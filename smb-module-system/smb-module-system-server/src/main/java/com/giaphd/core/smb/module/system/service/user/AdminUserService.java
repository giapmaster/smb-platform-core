package com.giaphd.core.smb.module.system.service.user;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.framework.common.util.collection.CollectionUtils;
import com.giaphd.core.smb.module.system.controller.admin.auth.vo.AuthRegisterReqVO;
import com.giaphd.core.smb.module.system.controller.admin.user.vo.profile.UserProfileUpdatePasswordReqVO;
import com.giaphd.core.smb.module.system.controller.admin.user.vo.profile.UserProfileUpdateReqVO;
import com.giaphd.core.smb.module.system.controller.admin.user.vo.user.UserImportExcelVO;
import com.giaphd.core.smb.module.system.controller.admin.user.vo.user.UserImportRespVO;
import com.giaphd.core.smb.module.system.controller.admin.user.vo.user.UserPageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.user.vo.user.UserSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.user.AdminUserDO;

import cn.hutool.core.collection.CollUtil;
import jakarta.validation.Valid;

/**
 * Backend user Service interface
 *
 * @author Taro path source code
 */
public interface AdminUserService {

    /**
     * Create a user
     *
     * @param createReqVO User Information
     * @return User number
     */
    Long createUser(@Valid UserSaveReqVO createReqVO);

    /**
     * Registered User
     *
     * @param registerReqVO User Information
     * @return User number
     */
    Long registerUser(@Valid AuthRegisterReqVO registerReqVO);

    /**
     * Modify the user
     *
     * @param updateReqVO User Information
     */
    void updateUser(@Valid UserSaveReqVO updateReqVO);

    /**
     * Update the user's last login information
     *
     * @param id User number
     * @param loginIp Log in IP
     */
    void updateUserLogin(Long id, String loginIp);

    /**
     * Modify the userindivualpeopleinformation
     *
     * @param id User number
     * @param reqVO User personal information
     */
    void updateUserProfile(Long id, @Valid UserProfileUpdateReqVO reqVO);

    /**
     * Modify the userindivualpeoplepassword
     *
     * @param id User number
     * @param reqVO Update user's personal password
     */
    void updateUserPassword(Long id, @Valid UserProfileUpdatePasswordReqVO reqVO);

    /**
     * Modify password
     *
     * @param id       User number
     * @param password password
     */
    void updateUserPassword(Long id, String password);

    /**
     * Modify status
     *
     * @param id     User number
     * @param status state
     */
    void updateUserStatus(Long id, Integer status);

    /**
     * Delete users
     *
     * @param id User number
     */
    void deleteUser(Long id);

    /**
     * batchDelete users
     *
     * @param ids User numberArray
     */
    void deleteUserList(List<Long> ids);

    /**
     * Query user by username
     *
     * @param username username
     * @return User object information
     */
    AdminUserDO getUserByUsername(String username);

    /**
     * Obtain users through mobile phone number
     *
     * @param mobile Phone number
     * @return User object information
     */
    AdminUserDO getUserByMobile(String mobile);

    /**
     * Get a user paging list
     *
     * @param reqVO Pagination conditions
     * @return Pagination list
     */
    PageResult<AdminUserDO> getUserPage(UserPageReqVO reqVO);

    /**
     * By user ID Query the user
     *
     * @param id userID
     * @return User object information
     */
    AdminUserDO getUser(Long id);

    /**
     * getSpecifydepartmentofuserArray
     *
     * @param deptIds Department array
     * @return userArray
     */
    List<AdminUserDO> getUserListByDeptIds(Collection<Long> deptIds);

    /**
     * getSpecifypostofuserArray
     *
     * @param postIds Job Array
     * @return userArray
     */
    List<AdminUserDO> getUserListByPostIds(Collection<Long> postIds);

    /**
     * getuserList
     *
     * @param ids User numberArray
     * @return userList
     */
    List<AdminUserDO> getUserList(Collection<Long> ids);

    /**
     * checkuserWewhetherhaveeffect。The following situations are deemed invalid:
     * 1. User numberDoes not exist
     * 2. userquiltbanuse
     *
     * @param ids User numberArray
     */
    void validateUserList(Collection<Long> ids);

    /**
     * getuser Map
     *
     * @param ids User numberArray
     * @return user Map
     */
    default Map<Long, AdminUserDO> getUserMap(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return new HashMap<>();
        }
        return CollectionUtils.convertMap(getUserList(ids), AdminUserDO::getId);
    }

    /**
     * getuserList，based onNick nameFuzzy Match
     *
     * @param nickname Nick name
     * @return userList
     */
    List<AdminUserDO> getUserListByNickname(String nickname);

    /**
     * batchImportuser
     *
     * @param importUsers     ImportuserList
     * @param isUpdateSupport Whether to support updates
     * @return Import results
     */
    UserImportRespVO importUserList(List<UserImportExcelVO> importUsers, boolean isUpdateSupport);

    /**
     * getSpecifystateofuserWe
     *
     * @param status state
     * @return userWe
     */
    List<AdminUserDO> getUserListByStatus(Integer status);

    /**
     * VerdictBreakpasswordWhether it matches
     *
     * @param rawPassword not yetadddenseofpassword
     * @param encodedPassword adddensebackofpassword
     * @return Whether it matches
     */
    boolean isPasswordMatch(String rawPassword, String encodedPassword);

}
