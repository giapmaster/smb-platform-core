package com.giaphd.core.smb.module.system.service.permission;

import static com.giaphd.core.smb.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.giaphd.core.smb.framework.common.util.collection.CollectionUtils.convertList;
import static com.giaphd.core.smb.framework.common.util.collection.CollectionUtils.convertMap;
import static com.giaphd.core.smb.module.system.dal.dataobject.permission.MenuDO.ID_ROOT;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.MENU_COMPONENT_NAME_DUPLICATE;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.MENU_EXISTS_CHILDREN;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.MENU_NAME_DUPLICATE;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.MENU_NOT_EXISTS;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.MENU_PARENT_ERROR;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.MENU_PARENT_NOT_DIR_OR_MENU;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.MENU_PARENT_NOT_EXISTS;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.module.system.controller.admin.permission.vo.menu.MenuListReqVO;
import com.giaphd.core.smb.module.system.controller.admin.permission.vo.menu.MenuSaveVO;
import com.giaphd.core.smb.module.system.dal.dataobject.permission.MenuDO;
import com.giaphd.core.smb.module.system.dal.mysql.permission.MenuMapper;
import com.giaphd.core.smb.module.system.dal.redis.RedisKeyConstants;
import com.giaphd.core.smb.module.system.enums.permission.MenuTypeEnum;
import com.giaphd.core.smb.module.system.service.tenant.TenantService;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Lists;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;

/**
 * menu Service accomplish
 *
 * @author Taro path source code
 */
@Service
@Slf4j
public class MenuServiceImpl implements MenuService {

    @Resource
    private MenuMapper menuMapper;
    @Resource
    private PermissionService permissionService;
    @Resource
    @Lazy // Delay to avoid cyclic dependencies reporting errors
    private TenantService tenantService;

    @Override
    @CacheEvict(value = RedisKeyConstants.PERMISSION_MENU_ID_LIST, key = "#createReqVO.permission",
            condition = "#createReqVO.permission != null")
    public Long createMenu(MenuSaveVO createReqVO) {
        // checkfathermenuexist
        validateParentMenu(createReqVO.getParentId(), null);
        // checkmenu（Own）
        validateMenuName(createReqVO.getParentId(), createReqVO.getName(), null);
        validateMenuComponentName(createReqVO.getComponentName(), null);

        // Insert the database
        MenuDO menu = BeanUtils.toBean(createReqVO, MenuDO.class);
        initMenuProperty(menu);
        menuMapper.insert(menu);
        // return
        return menu.getId();
    }

    @Override
    @CacheEvict(value = RedisKeyConstants.PERMISSION_MENU_ID_LIST,
            allEntries = true) // allEntries Clear all caches because permission If changed, it involves two new and old permission。Direct cleaning, simple and effective
    public void updateMenu(MenuSaveVO updateReqVO) {
        // checkrenewofmenuwhetherexist
        if (menuMapper.selectById(updateReqVO.getId()) == null) {
            throw exception(MENU_NOT_EXISTS);
        }
        // checkfathermenuexist
        validateParentMenu(updateReqVO.getParentId(), updateReqVO.getId());
        // checkmenu（Own）
        validateMenuName(updateReqVO.getParentId(), updateReqVO.getName(), updateReqVO.getId());
        validateMenuComponentName(updateReqVO.getComponentName(), updateReqVO.getId());

        // Update to database
        MenuDO updateObj = BeanUtils.toBean(updateReqVO, MenuDO.class);
        initMenuProperty(updateObj);
        menuMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(value = RedisKeyConstants.PERMISSION_MENU_ID_LIST,
            allEntries = true) // allEntries Clear all caches becausethishourNoKnowroad id Corresponding permission How much is it。Direct cleaning, simple and effective
    public void deleteMenu(Long id) {
        // checkwhetherreturnhavesonmenu
        if (menuMapper.selectCountByParentId(id) > 0) {
            throw exception(MENU_EXISTS_CHILDREN);
        }
        // checkdeleteofmenuwhetherexist
        if (menuMapper.selectById(id) == null) {
            throw exception(MENU_NOT_EXISTS);
        }
        // Tag removal
        menuMapper.deleteById(id);
        // Delete permissions granted to roles
        permissionService.processMenuDeleted(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(value = RedisKeyConstants.PERMISSION_MENU_ID_LIST,
            allEntries = true) // allEntries Clear all caches because Spring Cache Not supported ids Batch Delete
    public void deleteMenuList(List<Long> ids) {
        // checkwhetherreturnhavesonmenu
        ids.forEach(id -> {
            if (menuMapper.selectCountByParentId(id) > 0) {
                throw exception(MENU_EXISTS_CHILDREN);
            }
        });

        // Tag removal
        menuMapper.deleteByIds(ids);
        // Delete permissions granted to roles
        ids.forEach(id -> permissionService.processMenuDeleted(id));
    }

    @Override
    public List<MenuDO> getMenuList() {
        return menuMapper.selectList();
    }

    @Override
    public List<MenuDO> getMenuListByTenant(MenuListReqVO reqVO) {
        // QueryPlacehavemenu，andFilter outclosecloseofnode
        List<MenuDO> menus = getMenuList(reqVO);
        // When multi-tenant is enabled，needwantFilter outnot yetopenPassofmenu
        tenantService.handleTenantMenu(menuIds -> menus.removeIf(menu -> !CollUtil.contains(menuIds, menu.getId())));
        return menus;
    }

    @Override
    public List<MenuDO> filterDisableMenus(List<MenuDO> menuList) {
        if (CollUtil.isEmpty(menuList)){
            return Collections.emptyList();
        }
        Map<Long, MenuDO> menuMap = convertMap(menuList, MenuDO::getId);

        // Traversal menu menu，checktry to findNoyesDisabledmenu，Add to enabledMenus result
        List<MenuDO> enabledMenus = new ArrayList<>();
        Set<Long> disabledMenuCache = new HashSet<>(); // liveDownDeliveryGo homesearchSearchPassquiltDisabledmenu，Prevent duplicate searches
        for (MenuDO menu : menuList) {
            if (isMenuDisabled(menu, menuMap, disabledMenuCache)) {
                continue;
            }
            enabledMenus.add(menu);
        }
        return enabledMenus;
    }

    private boolean isMenuDisabled(MenuDO node, Map<Long, MenuDO> menuMap, Set<Long> disabledMenuCache) {
        // If it has been determined that the node is disabled, it will be terminated directly
        if (disabledMenuCache.contains(node.getId())) {
            return true;
        }

        // 1. First determine whether you are disabled
        if (CommonStatusEnum.isDisable(node.getStatus())) {
            disabledMenuCache.add(node.getId());
            return true;
        }

        // 2. Traversalarrive parentId It is the root node, no judgment is required
        Long parentId = node.getParentId();
        if (ObjUtil.equal(parentId, ID_ROOT)) {
            return false;
        }

        // 3. FollowContinuedTraversal parent node
        MenuDO parent = menuMap.get(parentId);
        if (parent == null || isMenuDisabled(parent, menuMap, disabledMenuCache)) {
            disabledMenuCache.add(node.getId());
            return true;
        }
        return false;
    }

    @Override
    public List<MenuDO> getMenuList(MenuListReqVO reqVO) {
        return menuMapper.selectList(reqVO);
    }

    @Override
    @Cacheable(value = RedisKeyConstants.PERMISSION_MENU_ID_LIST, key = "#permission")
    public List<Long> getMenuIdListByPermissionFromCache(String permission) {
        List<MenuDO> menus = menuMapper.selectListByPermission(permission);
        return convertList(menus, MenuDO::getId);
    }

    @Override
    public MenuDO getMenu(Long id) {
        return menuMapper.selectById(id);
    }

    @Override
    public List<MenuDO> getMenuList(Collection<Long> ids) {
        // when ids When empty，returnoneindivualnullofRealityexampleObject
        if (CollUtil.isEmpty(ids)) {
            return Lists.newArrayList();
        }
        return menuMapper.selectByIds(ids);
    }

    /**
     * checkfathermenuwhethercombineLaw
     * <p>
     * 1. Noableset upSetOwnforfathermenu
     * 2. fathermenuDoes not exist
     * 3. fathermenuMust be {@link MenuTypeEnum#MENU} menutype
     *
     * @param parentId fathermenuserial number
     * @param childId  whenforwardmenuserial number
     */
    @VisibleForTesting
    void validateParentMenu(Long parentId, Long childId) {
        if (parentId == null || ID_ROOT.equals(parentId)) {
            return;
        }
        // Noableset upSetOwnforfathermenu
        if (parentId.equals(childId)) {
            throw exception(MENU_PARENT_ERROR);
        }
        MenuDO menu = menuMapper.selectById(parentId);
        // fathermenuDoes not exist
        if (menu == null) {
            throw exception(MENU_PARENT_NOT_EXISTS);
        }
        // fathermenuMust beMeaningrecordormenutype
        if (!MenuTypeEnum.DIR.getType().equals(menu.getType())
                && !MenuTypeEnum.MENU.getType().equals(menu.getType())) {
            throw exception(MENU_PARENT_NOT_DIR_OR_MENU);
        }
    }

    /**
     * checkmenuwhethercombineLaw
     * <p>
     * 1. checkMutuallysamefathermenuserial numberDown，whetherexistMutuallysameofmenuname
     *
     * @param name     menuname
     * @param parentId fathermenuserial number
     * @param id       menuserial number
     */
    @VisibleForTesting
    void validateMenuName(Long parentId, String name, Long id) {
        MenuDO menu = menuMapper.selectByParentIdAndName(parentId, name);
        if (menu == null) {
            return;
        }
        // if id It is empty, which means you don't need to compare whether it is the same id ofmenu
        if (!menu.getId().equals(id)) {
            throw exception(MENU_NAME_DUPLICATE);
        }
    }

    /**
     * checkmenuComponent namewhethercombineLaw
     *
     * @param componentName Component name
     * @param id            menuserial number
     */
    @VisibleForTesting
    void validateMenuComponentName(String componentName, Long id) {
        if (StrUtil.isBlank(componentName)) {
            return;
        }
        MenuDO menu = menuMapper.selectByComponentName(componentName);
        if (menu == null) {
            return;
        }
        // if id It is empty, which means you don't need to compare whether it is the same id ofmenu
        if (id == null) {
            return;
        }
        if (!menu.getId().equals(id)) {
            throw exception(MENU_COMPONENT_NAME_DUPLICATE);
        }
    }

    /**
     * initializationmenuofPassuseproperty。
     * <p>
     * For example，OnlyhaveMeaningrecordormenutypeofmenu，Set icon
     *
     * @param menu menu
     */
    private void initMenuProperty(MenuDO menu) {
        // menuforaccording tobuttontypehour，No need component、icon、path Attributes, empty
        if (MenuTypeEnum.BUTTON.getType().equals(menu.getType())) {
            menu.setComponent("");
            menu.setComponentName("");
            menu.setIcon("");
            menu.setPath("");
        }
    }

}
