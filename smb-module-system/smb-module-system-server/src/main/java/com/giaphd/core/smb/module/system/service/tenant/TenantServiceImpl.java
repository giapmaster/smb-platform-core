package com.giaphd.core.smb.module.system.service.tenant;

import static com.giaphd.core.smb.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.TENANT_CAN_NOT_UPDATE_SYSTEM;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.TENANT_DISABLE;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.TENANT_EXPIRE;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.TENANT_NAME_DUPLICATE;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.TENANT_NOT_EXISTS;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.TENANT_WEBSITE_DUPLICATE;
import static java.util.Collections.singleton;

import java.util.List;
import java.util.Objects;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.framework.common.util.collection.CollectionUtils;
import com.giaphd.core.smb.framework.common.util.date.DateUtils;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.framework.datapermission.core.annotation.DataPermission;
import com.giaphd.core.smb.framework.tenant.config.TenantProperties;
import com.giaphd.core.smb.framework.tenant.core.context.TenantContextHolder;
import com.giaphd.core.smb.framework.tenant.core.util.TenantUtils;
import com.giaphd.core.smb.module.system.controller.admin.permission.vo.role.RoleSaveReqVO;
import com.giaphd.core.smb.module.system.controller.admin.tenant.vo.tenant.TenantPageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.tenant.vo.tenant.TenantSaveReqVO;
import com.giaphd.core.smb.module.system.convert.tenant.TenantConvert;
import com.giaphd.core.smb.module.system.dal.dataobject.permission.MenuDO;
import com.giaphd.core.smb.module.system.dal.dataobject.permission.RoleDO;
import com.giaphd.core.smb.module.system.dal.dataobject.tenant.TenantDO;
import com.giaphd.core.smb.module.system.dal.dataobject.tenant.TenantPackageDO;
import com.giaphd.core.smb.module.system.dal.mysql.tenant.TenantMapper;
import com.giaphd.core.smb.module.system.enums.permission.RoleCodeEnum;
import com.giaphd.core.smb.module.system.enums.permission.RoleTypeEnum;
import com.giaphd.core.smb.module.system.service.permission.MenuService;
import com.giaphd.core.smb.module.system.service.permission.PermissionService;
import com.giaphd.core.smb.module.system.service.permission.RoleService;
import com.giaphd.core.smb.module.system.service.tenant.handler.TenantInfoHandler;
import com.giaphd.core.smb.module.system.service.tenant.handler.TenantMenuHandler;
import com.giaphd.core.smb.module.system.service.user.AdminUserService;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjectUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;

/**
 * Tenant Service Implementation Class
 *
 * @author Taro path source code
 */
@Service
@Validated
@Slf4j
public class TenantServiceImpl implements TenantService {

    @SuppressWarnings("SpringJavaAutowiredFieldsWarningInspection")
    @Autowired(required = false) // because smbtenant.enable Configuration Items，CanbycloseclosemanyTenantFunctions，So here we can only do not force injection
    private TenantProperties tenantProperties;

    @Resource
    private TenantMapper tenantMapper;

    @Resource
    private TenantPackageService tenantPackageService;
    @Resource
    @Lazy // Delay to avoid cyclic dependencies reporting errors
    private AdminUserService userService;
    @Resource
    private RoleService roleService;
    @Resource
    private MenuService menuService;
    @Resource
    private PermissionService permissionService;

    @Override
    public List<Long> getTenantIdList() {
        List<TenantDO> tenants = tenantMapper.selectList();
        return CollectionUtils.convertList(tenants, TenantDO::getId);
    }

    @Override
    public void validTenant(Long id) {
        TenantDO tenant = getTenant(id);
        if (tenant == null) {
            throw exception(TENANT_NOT_EXISTS);
        }
        if (tenant.getStatus().equals(CommonStatusEnum.DISABLE.getStatus())) {
            throw exception(TENANT_DISABLE, tenant.getName());
        }
        if (DateUtils.isExpired(tenant.getExpireTime())) {
            throw exception(TENANT_EXPIRE, tenant.getName());
        }
    }

    @Override
    @DSTransactional // Multiple data sources, use @DSTransactional Ensure local transactions and data source switching
    @DataPermission(enable = false) // See https://gitee.com/zhijiantianya/ruoyi-vue-pro/pulls/1154 illustrate
    public Long createTenant(TenantSaveReqVO createReqVO) {
        // checkTenantnamewhetherHeavycomplex
        validTenantNameDuplicate(createReqVO.getName(), null);
        // checkTenantdomain namewhetherHeavycomplex
        validTenantWebsiteDuplicate(createReqVO.getWebsites(), null);
        // Verification package is disabled
        TenantPackageDO tenantPackage = tenantPackageService.validTenantPackage(createReqVO.getPackageId());

        // createTenant
        TenantDO tenant = BeanUtils.toBean(createReqVO, TenantDO.class);
        tenantMapper.insert(tenant);
        // createTenantofmanagemember
        TenantUtils.execute(tenant.getId(), () -> {
            // Create a role
            Long roleId = createRole(tenantPackage);
            // Create a user and assign a role
            Long userId = createUser(roleId, createReqVO);
            // ReviseTenantofmanagemember
            tenantMapper.updateById(new TenantDO().setId(tenant.getId()).setContactUserId(userId));
        });
        return tenant.getId();
    }

    private Long createUser(Long roleId, TenantSaveReqVO createReqVO) {
        // Create a user
        Long userId = userService.createUser(TenantConvert.INSTANCE.convert02(createReqVO));
        // Assign roles
        permissionService.assignUserRole(userId, singleton(roleId));
        return userId;
    }

    private Long createRole(TenantPackageDO tenantPackage) {
        // Create a role
        RoleSaveReqVO reqVO = new RoleSaveReqVO();
        reqVO.setName(RoleCodeEnum.TENANT_ADMIN.getName()).setCode(RoleCodeEnum.TENANT_ADMIN.getCode())
                .setSort(0).setRemark("Automatically generated by the system");
        Long roleId = roleService.createRole(reqVO, RoleTypeEnum.SYSTEM.getType());
        // Assign permissions
        permissionService.assignRoleMenu(roleId, tenantPackage.getMenuIds());
        return roleId;
    }

    @Override
    @DSTransactional // Multiple data sources, use @DSTransactional Ensure local transactions and data source switching
    public void updateTenant(TenantSaveReqVO updateReqVO) {
        // Verify existence
        TenantDO tenant = validateUpdateTenant(updateReqVO.getId());
        // checkTenantnamewhetherHeavycomplex
        validTenantNameDuplicate(updateReqVO.getName(), updateReqVO.getId());
        // checkTenantdomain namewhetherHeavycomplex
        validTenantWebsiteDuplicate(updateReqVO.getWebsites(), updateReqVO.getId());
        // Verification package is disabled
        TenantPackageDO tenantPackage = tenantPackageService.validTenantPackage(updateReqVO.getPackageId());

        // renewTenant
        TenantDO updateObj = BeanUtils.toBean(updateReqVO, TenantDO.class);
        tenantMapper.updateById(updateObj);
        // If the package changes, modify the permissions of its role
        if (ObjectUtil.notEqual(tenant.getPackageId(), updateReqVO.getPackageId())) {
            updateTenantRoleMenu(tenant.getId(), tenantPackage.getMenuIds());
        }
    }

    private void validTenantNameDuplicate(String name, Long id) {
        TenantDO tenant = tenantMapper.selectByName(name);
        if (tenant == null) {
            return;
        }
        // if id Empty，illustrateNouseCompareComparativewhetherforMutuallysamenameofTenant
        if (id == null) {
            throw exception(TENANT_NAME_DUPLICATE, name);
        }
        if (!tenant.getId().equals(id)) {
            throw exception(TENANT_NAME_DUPLICATE, name);
        }
    }

    private void validTenantWebsiteDuplicate(List<String> websites, Long excludeId) {
        if (CollUtil.isEmpty(websites)) {
            return;
        }
        websites.forEach(website -> {
            List<TenantDO> tenants = tenantMapper.selectListByWebsite(website);
            if (excludeId != null) {
                tenants.removeIf(tenant -> tenant.getId().equals(excludeId));
            }
            if (CollUtil.isNotEmpty(tenants)) {
                throw exception(TENANT_WEBSITE_DUPLICATE, website);
            }
        });
    }

    @Override
    @DSTransactional
    public void updateTenantRoleMenu(Long tenantId, Set<Long> menuIds) {
        TenantUtils.execute(tenantId, () -> {
            // Obtain all characters
            List<RoleDO> roles = roleService.getRoleList();
            roles.forEach(role -> Assert.isTrue(tenantId.equals(role.getTenantId()), "Role({}/{}) TenantNomatch",
                    role.getId(), role.getTenantId(), tenantId)); // Bottom verification
            // HeavynewpointmatchEachRoleofPermissions
            roles.forEach(role -> {
                // ifyesTenantmanagemember，HeavynewpointmatchThatPermissionsforTenantsetmealofPermissions
                if (Objects.equals(role.getCode(), RoleCodeEnum.TENANT_ADMIN.getCode())) {
                    permissionService.assignRoleMenu(role.getId(), menuIds);
                    log.info("[updateTenantRoleMenu][Tenantmanagemember({}/{}) The permissions of({})]", role.getId(), role.getTenantId(), menuIds);
                    return;
                }
                // ifyesThatheRole，Remove permissions exceeding the package
                Set<Long> roleMenuIds = permissionService.getRoleMenuListByRoleId(role.getId());
                roleMenuIds = CollUtil.intersectionDistinct(roleMenuIds, menuIds);
                permissionService.assignRoleMenu(role.getId(), roleMenuIds);
                log.info("[updateTenantRoleMenu][Role({}/{}) The permissions of({})]", role.getId(), role.getTenantId(), roleMenuIds);
            });
        });
    }

    @Override
    public void deleteTenant(Long id) {
        // Verify existence
        validateUpdateTenant(id);
        // delete
        tenantMapper.deleteById(id);
    }

    @Override
    public void deleteTenantList(List<Long> ids) {
        // 1. Verify existence
        ids.forEach(this::validateUpdateTenant);

        // 2. batchdelete
        tenantMapper.deleteByIds(ids);
    }

    private TenantDO validateUpdateTenant(Long id) {
        TenantDO tenant = tenantMapper.selectById(id);
        if (tenant == null) {
            throw exception(TENANT_NOT_EXISTS);
        }
        // InsideSetTenant，NoallowMaydelete
        if (isSystemTenant(tenant)) {
            throw exception(TENANT_CAN_NOT_UPDATE_SYSTEM);
        }
        return tenant;
    }

    @Override
    public TenantDO getTenant(Long id) {
        return tenantMapper.selectById(id);
    }

    @Override
    public PageResult<TenantDO> getTenantPage(TenantPageReqVO pageReqVO) {
        return tenantMapper.selectPage(pageReqVO);
    }

    @Override
    public TenantDO getTenantByName(String name) {
        return tenantMapper.selectByName(name);
    }

    @Override
    public TenantDO getTenantByWebsite(String website) {
        List<TenantDO> tenants = tenantMapper.selectListByWebsite(website);
        return CollUtil.getFirst(tenants);
    }

    @Override
    public Long getTenantCountByPackageId(Long packageId) {
        return tenantMapper.selectCountByPackageId(packageId);
    }

    @Override
    public List<TenantDO> getTenantListByPackageId(Long packageId) {
        return tenantMapper.selectListByPackageId(packageId);
    }

    @Override
    public List<TenantDO> getTenantListByStatus(Integer status) {
        return tenantMapper.selectListByStatus(status);
    }

    @Override
    public void handleTenantInfo(TenantInfoHandler handler) {
        // ifbanuse，No logic is executed
        if (isTenantDisable()) {
            return;
        }
        // getTenant
        TenantDO tenant = getTenant(TenantContextHolder.getRequiredTenantId());
        // Execute the processor
        handler.handle(tenant);
    }

    @Override
    public void handleTenantMenu(TenantMenuHandler handler) {
        // ifbanuse，No logic is executed
        if (isTenantDisable()) {
            return;
        }
        // getTenant，Then get the menu
        TenantDO tenant = getTenant(TenantContextHolder.getRequiredTenantId());
        Set<Long> menuIds;
        if (isSystemTenant(tenant)) { // systemTenant，The menu is full
            menuIds = CollectionUtils.convertSet(menuService.getMenuList(), MenuDO::getId);
        } else {
            menuIds = tenantPackageService.getTenantPackage(tenant.getPackageId()).getMenuIds();
        }
        // Execute the processor
        handler.handle(menuIds);
    }

    private static boolean isSystemTenant(TenantDO tenant) {
        return Objects.equals(tenant.getPackageId(), TenantDO.PACKAGE_ID_SYSTEM);
    }

    private boolean isTenantDisable() {
        return tenantProperties == null || Boolean.FALSE.equals(tenantProperties.getEnable());
    }

}
