package com.giaphd.core.smb.module.system.service.permission;

import java.util.Collection;
import java.util.List;
import java.util.Set;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.controller.admin.permission.vo.role.RolePageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.permission.vo.role.RoleSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.permission.RoleDO;

import jakarta.validation.Valid;

/**
 * Role Service interface
 *
 * @author Taro path source code
 */
public interface RoleService {

    /**
     * createRole
     *
     * @param createReqVO createRoleinformation
     * @param type Roletype
     * @return Roleserial number
     */
    Long createRole(@Valid RoleSaveReqVO createReqVO, Integer type);

    /**
     * renewRole
     *
     * @param updateReqVO renewRoleinformation
     */
    void updateRole(@Valid RoleSaveReqVO updateReqVO);

    /**
     * deleteRole
     *
     * @param id Roleserial number
     */
    void deleteRole(Long id);

    /**
     * Batch DeleteRole
     *
     * @param ids RoleNumbered array
     */
    void deleteRoleList(List<Long> ids);

    /**
     * set upSetRoleofdataPermissions
     *
     * @param id Roleserial number
     * @param dataScope Data range
     * @param dataScopeDeptIds Department number array
     */
    void updateRoleDataScope(Long id, Integer dataScope, Set<Long> dataScopeDeptIds);

    /**
     * getRole
     *
     * @param id Roleserial number
     * @return Role
     */
    RoleDO getRole(Long id);

    /**
     * getRole，From cache
     *
     * @param id Roleserial number
     * @return Role
     */
    RoleDO getRoleFromCache(Long id);

    /**
     * getRoleList
     *
     * @param ids RoleNumbered array
     * @return RoleList
     */
    List<RoleDO> getRoleList(Collection<Long> ids);

    /**
     * getRoleArray，From cache
     *
     * @param ids RoleNumbered array
     * @return RoleArray
     */
    List<RoleDO> getRoleListFromCache(Collection<Long> ids);

    /**
     * getRoleList
     *
     * @param statuses Filter status
     * @return RoleList
     */
    List<RoleDO> getRoleListByStatus(Collection<Integer> statuses);

    /**
     * getPlacehaveRoleList
     *
     * @return RoleList
     */
    List<RoleDO> getRoleList();

    /**
     * getRolePagination
     *
     * @param reqVO RolePagination query
     * @return RolePagination results
     */
    PageResult<RoleDO> getRolePage(RolePageReqVO reqVO);

    /**
     * VerdictBreakRoleNumbered arraymiddle，Is there an administrator
     *
     * @param ids RoleNumbered array
     * @return Is there an administrator
     */
    boolean hasAnySuperAdmin(Collection<Long> ids);

    /**
     * checkRoleWewhetherhaveeffect。The following situations are deemed invalid:
     * 1. Roleserial numberDoes not exist
     * 2. Rolequiltbanuse
     *
     * @param ids RoleNumbered array
     */
    void validateRoleList(Collection<Long> ids);

}
