package com.giaphd.core.smb.module.system.service.permission;

import static com.giaphd.core.smb.framework.common.util.collection.CollectionUtils.convertSet;
import static com.giaphd.core.smb.framework.common.util.json.JsonUtils.toJsonString;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.giaphd.core.smb.framework.common.biz.system.permission.dto.DeptDataPermissionRespDTO;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.common.util.collection.CollectionUtils;
import com.giaphd.core.smb.framework.datapermission.core.annotation.DataPermission;
import com.giaphd.core.smb.module.system.dal.dataobject.permission.MenuDO;
import com.giaphd.core.smb.module.system.dal.dataobject.permission.RoleDO;
import com.giaphd.core.smb.module.system.dal.dataobject.permission.RoleMenuDO;
import com.giaphd.core.smb.module.system.dal.dataobject.permission.UserRoleDO;
import com.giaphd.core.smb.module.system.dal.mysql.permission.RoleMenuMapper;
import com.giaphd.core.smb.module.system.dal.mysql.permission.UserRoleMapper;
import com.giaphd.core.smb.module.system.dal.redis.RedisKeyConstants;
import com.giaphd.core.smb.module.system.enums.permission.DataScopeEnum;
import com.giaphd.core.smb.module.system.service.dept.DeptService;
import com.giaphd.core.smb.module.system.service.user.AdminUserService;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Suppliers;
import com.google.common.collect.Sets;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.extra.spring.SpringUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;

/**
 * Permissions Service Implementation Class
 *
 * @author Taro path source code
 */
@Service
@Slf4j
public class PermissionServiceImpl implements PermissionService {

    @Resource
    private RoleMenuMapper roleMenuMapper;
    @Resource
    private UserRoleMapper userRoleMapper;

    @Resource
    private RoleService roleService;
    @Resource
    private MenuService menuService;
    @Resource
    private DeptService deptService;
    @Resource
    private AdminUserService userService;

    @Override
    public boolean hasAnyPermissions(Long userId, String... permissions) {
        // If empty，illustratealreadythroughhavePermissions
        if (ArrayUtil.isEmpty(permissions)) {
            return true;
        }

        // Obtain the currently logged in role。If empty，illustratewithouthavePermissions
        List<RoleDO> roles = getEnableUserRoleListByUserIdFromCache(userId);
        if (CollUtil.isEmpty(roles)) {
            return false;
        }

        // Situation 1：TraversalVerdictBreakEachPermissions，If there is a satisfying，illustratehavePermissions
        for (String permission : permissions) {
            if (hasAnyPermission(roles, permission)) {
                return true;
            }
        }

        // Situation 2：If it's super，alsoillustratehavePermissions
        return roleService.hasAnySuperAdmin(convertSet(roles, RoleDO::getId));
    }

    /**
     * Determine whether the specified role has it permission Permissions
     *
     * @param roles Specify a role array
     * @param permission PermissionsLogo
     * @return Do you have it
     */
    private boolean hasAnyPermission(List<RoleDO> roles, String permission) {
        List<Long> menuIds = menuService.getMenuIdListByPermissionFromCache(permission);
        // Adopt strict mode，ifPermissionstry to findNoarriveCorresponding Menu oftalk，alsorecognizeforwithouthavePermissions
        if (CollUtil.isEmpty(menuIds)) {
            return false;
        }

        // VerdictBreakwhetherhavePermissions
        Set<Long> roleIds = convertSet(roles, RoleDO::getId);
        for (Long menuId : menuIds) {
            // Obtain a collection of role numbers that have this menu
            Set<Long> menuRoleIds = getSelf().getMenuRoleIdListByMenuIdFromCache(menuId);
            // If there is an intersection，illustratehavePermissions
            if (CollUtil.containsAny(menuRoleIds, roleIds)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean hasAnyRoles(Long userId, String... roles) {
        // If empty，illustratealreadythroughhavePermissions
        if (ArrayUtil.isEmpty(roles)) {
            return true;
        }

        // Obtain the currently logged in role。If empty，illustratewithouthavePermissions
        List<RoleDO> roleList = getEnableUserRoleListByUserIdFromCache(userId);
        if (CollUtil.isEmpty(roleList)) {
            return false;
        }

        // Determine whether there is a role
        Set<String> userRoles = convertSet(roleList, RoleDO::getCode);
        return CollUtil.containsAny(userRoles, Sets.newHashSet(roles));
    }

    // ========== Role-Menu related methods  ==========

    @Override
    @DSTransactional // Multiple data sources, use @DSTransactional Ensure local transactions and data source switching
    @Caching(evict = {
            @CacheEvict(value = RedisKeyConstants.MENU_ROLE_ID_LIST,
            allEntries = true),
            @CacheEvict(value = RedisKeyConstants.PERMISSION_MENU_ID_LIST,
            allEntries = true) // allEntries Clear all caches, mainly updates involved menuIds More, batches will be faster
    })
    public void assignRoleMenu(Long roleId, Set<Long> menuIds) {
        // getRoleEmbracehaveMenu number
        Set<Long> dbMenuIds = convertSet(roleMenuMapper.selectListByRoleId(roleId), RoleMenuDO::getMenuId);
        // Calculate newly added and deleted menu numbers
        Set<Long> menuIdList = CollUtil.emptyIfNull(menuIds);
        Collection<Long> createMenuIds = CollUtil.subtract(menuIdList, dbMenuIds);
        Collection<Long> deleteMenuIds = CollUtil.subtract(dbMenuIds, menuIdList);
        // Perform new additions and deletes。No processing is required for authorized menus
        if (CollUtil.isNotEmpty(createMenuIds)) {
            roleMenuMapper.insertBatch(CollectionUtils.convertList(createMenuIds, menuId -> {
                RoleMenuDO entity = new RoleMenuDO();
                entity.setRoleId(roleId);
                entity.setMenuId(menuId);
                return entity;
            }));
        }
        if (CollUtil.isNotEmpty(deleteMenuIds)) {
            roleMenuMapper.deleteListByRoleIdAndMenuIds(roleId, deleteMenuIds);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @Caching(evict = {
            @CacheEvict(value = RedisKeyConstants.MENU_ROLE_ID_LIST,
                    allEntries = true), // allEntries Clear all caches, it is not convenient to obtain here roleId Corresponding menu Caches
            @CacheEvict(value = RedisKeyConstants.USER_ROLE_ID_LIST,
                    allEntries = true) // allEntries Clear all caches, it is not convenient to obtain here roleId Corresponding user Caches
    })
    public void processRoleDeleted(Long roleId) {
        // Tag removal UserRole
        userRoleMapper.deleteListByRoleId(roleId);
        // Tag removal RoleMenu
        roleMenuMapper.deleteListByRoleId(roleId);
    }

    @Override
    @CacheEvict(value = RedisKeyConstants.MENU_ROLE_ID_LIST, key = "#menuId")
    public void processMenuDeleted(Long menuId) {
        roleMenuMapper.deleteListByMenuId(menuId);
    }

    @Override
    public Set<Long> getRoleMenuListByRoleId(Collection<Long> roleIds) {
        if (CollUtil.isEmpty(roleIds)) {
            return Collections.emptySet();
        }

        // If you are an administrator, get all menu numbers
        if (roleService.hasAnySuperAdmin(roleIds)) {
            return convertSet(menuService.getMenuList(), MenuDO::getId);
        }
        // If you are not an administrator, get the menu number you have
        return convertSet(roleMenuMapper.selectListByRoleId(roleIds), RoleMenuDO::getMenuId);
    }

    @Override
    @Cacheable(value = RedisKeyConstants.MENU_ROLE_ID_LIST, key = "#menuId")
    public Set<Long> getMenuRoleIdListByMenuIdFromCache(Long menuId) {
        return convertSet(roleMenuMapper.selectListByMenuId(menuId), RoleMenuDO::getRoleId);
    }

    // ========== user-RoleofMutuallyclosemethod  ==========

    @Override
    @DSTransactional // Multiple data sources, use @DSTransactional Ensure local transactions and data source switching
    @CacheEvict(value = RedisKeyConstants.USER_ROLE_ID_LIST, key = "#userId")
    public void assignUserRole(Long userId, Set<Long> roleIds) {
        // getRoleEmbracehaveRoleserial number
        Set<Long> dbRoleIds = convertSet(userRoleMapper.selectListByUserId(userId),
                UserRoleDO::getRoleId);
        // calculateNewanddeleteofRoleserial number
        Set<Long> roleIdList = CollUtil.emptyIfNull(roleIds);
        Collection<Long> createRoleIds = CollUtil.subtract(roleIdList, dbRoleIds);
        Collection<Long> deleteMenuIds = CollUtil.subtract(dbRoleIds, roleIdList);
        // Perform new additions and deletes。rightAtalreadythroughAuthorizationofRole，No need to do anything
        if (!CollectionUtil.isEmpty(createRoleIds)) {
            userRoleMapper.insertBatch(CollectionUtils.convertList(createRoleIds, roleId -> {
                UserRoleDO entity = new UserRoleDO();
                entity.setUserId(userId);
                entity.setRoleId(roleId);
                return entity;
            }));
        }
        if (!CollectionUtil.isEmpty(deleteMenuIds)) {
            userRoleMapper.deleteListByUserIdAndRoleIdIds(userId, deleteMenuIds);
        }
    }

    @Override
    @CacheEvict(value = RedisKeyConstants.USER_ROLE_ID_LIST, key = "#userId")
    public void processUserDeleted(Long userId) {
        userRoleMapper.deleteListByUserId(userId);
    }

    @Override
    public Set<Long> getUserRoleIdListByUserId(Long userId) {
        return convertSet(userRoleMapper.selectListByUserId(userId), UserRoleDO::getRoleId);
    }

    @Override
    @Cacheable(value = RedisKeyConstants.USER_ROLE_ID_LIST, key = "#userId")
    public Set<Long> getUserRoleIdListByUserIdFromCache(Long userId) {
        return getUserRoleIdListByUserId(userId);
    }

    @Override
    public Set<Long> getUserRoleIdListByRoleId(Collection<Long> roleIds) {
        return convertSet(userRoleMapper.selectListByRoleIds(roleIds), UserRoleDO::getUserId);
    }

    /**
     * getuserEmbracehaveofRole，andandthissomeRoleyesOpen statusof
     *
     * @param userId userserial number
     * @return userEmbracehaveofRole
     */
    @VisibleForTesting
    List<RoleDO> getEnableUserRoleListByUserIdFromCache(Long userId) {
        // getuserEmbracehaveofRoleserial number
        Set<Long> roleIds = getSelf().getUserRoleIdListByUserIdFromCache(userId);
        // getRoleArray，andshiftremovequiltbanuseof
        List<RoleDO> roles = roleService.getRoleListFromCache(roleIds);
        roles.removeIf(role -> !CommonStatusEnum.ENABLE.getStatus().equals(role.getStatus()));
        return roles;
    }

    // ========== user-Departmental related methods  ==========

    @Override
    public void assignRoleDataScope(Long roleId, Integer dataScope, Set<Long> dataScopeDeptIds) {
        roleService.updateRoleDataScope(roleId, dataScope, dataScopeDeptIds);
    }

    @Override
    @DataPermission(enable = false) // closeclosedataPermissions，NoOf courseAt oncemeetingoutnowDeliveryGo homeGetdataPermissionsofquestion
    public DeptDataPermissionRespDTO getDeptDataPermission(Long userId) {
        // getuserofRole
        List<RoleDO> roles = getEnableUserRoleListByUserIdFromCache(userId);

        // ifRoleEmpty，butOnlyableCheckOwn
        DeptDataPermissionRespDTO result = new DeptDataPermissionRespDTO();
        if (CollUtil.isEmpty(roles)) {
            result.setSelf(true);
            return result;
        }

        // getuserofDepartment numberofcache，pass Guava of Suppliers Lazy evaluation, that is, there is and only the first time it is initiated DB ofQuery
        Supplier<Long> userDeptId = Suppliers.memoize(() -> userService.getUser(userId).getDeptId());
        // TraversalEachRole，calculate
        for (RoleDO role : roles) {
            // When empty, skip
            if (role.getDataScope() == null) {
                continue;
            }
            // Situation 1,ALL
            if (Objects.equals(role.getDataScope(), DataScopeEnum.ALL.getScope())) {
                result.setAll(true);
                continue;
            }
            // Situation 2,DEPT_CUSTOM
            if (Objects.equals(role.getDataScope(), DataScopeEnum.DEPT_CUSTOM.getScope())) {
                CollUtil.addAll(result.getDeptIds(), role.getDataScopeDeptIds());
                // When customizing visible department，ensureCanbylookarriveOwnPlaceexistofdepartment。Otherwise, there may be problems in some scenarios。
                // For example, when logging in, based t_user of username The query may be dept_id Filter out
                CollUtil.addAll(result.getDeptIds(), userDeptId.get());
                continue;
            }
            // Situation 3,DEPT_ONLY
            if (Objects.equals(role.getDataScope(), DataScopeEnum.DEPT_ONLY.getScope())) {
                CollectionUtils.addIfNotNull(result.getDeptIds(), userDeptId.get());
                continue;
            }
            // Situation 4,DEPT_DEPT_AND_CHILD
            if (Objects.equals(role.getDataScope(), DataScopeEnum.DEPT_AND_CHILD.getScope())) {
                CollUtil.addAll(result.getDeptIds(), deptService.getChildDeptIdListFromCache(userDeptId.get()));
                // Add your own department number
                CollUtil.addAll(result.getDeptIds(), userDeptId.get());
                continue;
            }
            // Situation 5,SELF
            if (Objects.equals(role.getDataScope(), DataScopeEnum.SELF.getScope())) {
                result.setSelf(true);
                continue;
            }
            // Unknown situation,error log Just
            log.error("[getDeptDataPermission][LoginUser({}) role({}) Unable to handle]", userId, toJsonString(result));
        }
        return result;
    }

    /**
     * getsincebodyofgenerationreasonObject，solve AOP Effective issues
     *
     * @return Own
     */
    private PermissionServiceImpl getSelf() {
        return SpringUtil.getBean(getClass());
    }

}
