package com.giaphd.core.smb.module.system.service.permission;

import static java.util.Collections.singleton;

import java.util.Collection;
import java.util.Set;

import com.giaphd.core.smb.framework.common.biz.system.permission.dto.DeptDataPermissionRespDTO;

/**
 * Permissions Service interface
 * <p>
 * Provide users-Role、Role-menu、Role-departmentofRelatedPermissionsdeal with
 *
 * @author Taro path source code
 */
public interface PermissionService {

    /**
     * VerdictBreakwhetherhavePermissions，Any one is fine
     *
     * @param userId      User number
     * @param permissions Permissions
     * @return whether
     */
    boolean hasAnyPermissions(Long userId, String... permissions);

    /**
     * VerdictBreakwhetherhaveRole，Any one is fine
     *
     * @param roles RoleArray
     * @return whether
     */
    boolean hasAnyRoles(Long userId, String... roles);

    // ========== Role-menuofMutuallyclosemethod  ==========

    /**
     * set upSetRolemenu
     *
     * @param roleId  Roleserial number
     * @param menuIds menuserial numbergather
     */
    void assignRoleMenu(Long roleId, Set<Long> menuIds);

    /**
     * deal withRoledeletehour，Delete associated authorization data
     *
     * @param roleId Roleserial number
     */
    void processRoleDeleted(Long roleId);

    /**
     * deal withmenudeletehour，Delete associated authorization data
     *
     * @param menuId menuserial number
     */
    void processMenuDeleted(Long menuId);

    /**
     * getRoleEmbracehaveofmenuserial numbergather
     *
     * @param roleId Roleserial number
     * @return menuserial numbergather
     */
    default Set<Long> getRoleMenuListByRoleId(Long roleId) {
        return getRoleMenuListByRoleId(singleton(roleId));
    }

    /**
     * getRoleWeEmbracehaveofmenuserial numbergather
     *
     * @param roleIds RoleNumbered array
     * @return menuserial numbergather
     */
    Set<Long> getRoleMenuListByRoleId(Collection<Long> roleIds);

    /**
     * getEmbracehaveSpecifymenuofRoleNumbered array，Get from cache
     *
     * @param menuId menuserial number
     * @return RoleNumbered array
     */
    Set<Long> getMenuRoleIdListByMenuIdFromCache(Long menuId);

    // ========== user-RoleofMutuallyclosemethod  ==========

    /**
     * set upSetuserRole
     *
     * @param userId  Roleserial number
     * @param roleIds Roleserial numbergather
     */
    void assignUserRole(Long userId, Set<Long> roleIds);

    /**
     * deal withuserdeletehour，Delete associated authorization data
     *
     * @param userId User number
     */
    void processUserDeleted(Long userId);

    /**
     * getEmbracehavemanyindivualRoleofUser numbergather
     *
     * @param roleIds Roleserial numbergather
     * @return User numbergather
     */
    Set<Long> getUserRoleIdListByRoleId(Collection<Long> roleIds);

    /**
     * getuserEmbracehaveofRoleserial numbergather
     *
     * @param userId User number
     * @return Roleserial numbergather
     */
    Set<Long> getUserRoleIdListByUserId(Long userId);

    /**
     * getuserEmbracehaveofRoleserial numbergather，Get from cache
     *
     * @param userId User number
     * @return Roleserial numbergather
     */
    Set<Long> getUserRoleIdListByUserIdFromCache(Long userId);

    // ========== user-Departmental related methods  ==========

    /**
     * set upSetRoleofdataPermissions
     *
     * @param roleId           Roleserial number
     * @param dataScope        Data range
     * @param dataScopeDeptIds Department number array
     */
    void assignRoleDataScope(Long roleId, Integer dataScope, Set<Long> dataScopeDeptIds);

    /**
     * getLog inuserDepartment ofdataPermissions
     *
     * @param userId User number
     * @return departmentdataPermissions
     */
    DeptDataPermissionRespDTO getDeptDataPermission(Long userId);

}
