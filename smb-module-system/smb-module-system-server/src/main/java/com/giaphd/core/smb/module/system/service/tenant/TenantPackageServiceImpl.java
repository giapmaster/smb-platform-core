package com.giaphd.core.smb.module.system.service.tenant;

import static com.giaphd.core.smb.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.TENANT_PACKAGE_DISABLE;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.TENANT_PACKAGE_NAME_DUPLICATE;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.TENANT_PACKAGE_NOT_EXISTS;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.TENANT_PACKAGE_USED;

import java.util.List;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.module.system.controller.admin.tenant.vo.packages.TenantPackagePageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.tenant.vo.packages.TenantPackageSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.tenant.TenantDO;
import com.giaphd.core.smb.module.system.dal.dataobject.tenant.TenantPackageDO;
import com.giaphd.core.smb.module.system.dal.mysql.tenant.TenantPackageMapper;
import com.google.common.annotations.VisibleForTesting;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import jakarta.annotation.Resource;

/**
 * Tenant package Service Implementation Class
 *
 * @author Taro path source code
 */
@Service
@Validated
public class TenantPackageServiceImpl implements TenantPackageService {

    @Resource
    private TenantPackageMapper tenantPackageMapper;

    @Resource
    @Lazy // Avoid cyclic dependency errors
    private TenantService tenantService;

    @Override
    public Long createTenantPackage(TenantPackageSaveReqVO createReqVO) {
        // Check whether the package name is duplicate
        validateTenantPackageNameUnique(null, createReqVO.getName());
        // insert
        TenantPackageDO tenantPackage = BeanUtils.toBean(createReqVO, TenantPackageDO.class);
        tenantPackageMapper.insert(tenantPackage);
        // return
        return tenantPackage.getId();
    }

    @Override
    @DSTransactional // Multiple data sources, use @DSTransactional Ensure local transactions and data source switching
    public void updateTenantPackage(TenantPackageSaveReqVO updateReqVO) {
        // Verify existence
        TenantPackageDO tenantPackage = validateTenantPackageExists(updateReqVO.getId());
        // Check whether the package name is duplicate
        validateTenantPackageNameUnique(updateReqVO.getId(), updateReqVO.getName());
        // renew
        TenantPackageDO updateObj = BeanUtils.toBean(updateReqVO, TenantPackageDO.class);
        tenantPackageMapper.updateById(updateObj);
        // If the menu changes, modify the menu for each tenant
        if (!CollUtil.isEqualList(tenantPackage.getMenuIds(), updateReqVO.getMenuIds())) {
            List<TenantDO> tenants = tenantService.getTenantListByPackageId(tenantPackage.getId());
            tenants.forEach(tenant -> tenantService.updateTenantRoleMenu(tenant.getId(), updateReqVO.getMenuIds()));
        }
    }

    @Override
    public void deleteTenantPackage(Long id) {
        // Verify existence
        validateTenantPackageExists(id);
        // Verification is in use
        validateTenantUsed(id);
        // delete
        tenantPackageMapper.deleteById(id);
    }

    @Override
    public void deleteTenantPackageList(List<Long> ids) {
        // 1. Verify that any tenants are using the package
        for (Long id : ids) {
            if (tenantService.getTenantCountByPackageId(id) > 0) {
                throw exception(TENANT_PACKAGE_USED);
            }
        }

        // 2. batchdelete
        tenantPackageMapper.deleteByIds(ids);
    }

    private TenantPackageDO validateTenantPackageExists(Long id) {
        TenantPackageDO tenantPackage = tenantPackageMapper.selectById(id);
        if (tenantPackage == null) {
            throw exception(TENANT_PACKAGE_NOT_EXISTS);
        }
        return tenantPackage;
    }

    private void validateTenantUsed(Long id) {
        if (tenantService.getTenantCountByPackageId(id) > 0) {
            throw exception(TENANT_PACKAGE_USED);
        }
    }

    @Override
    public TenantPackageDO getTenantPackage(Long id) {
        return tenantPackageMapper.selectById(id);
    }

    @Override
    public PageResult<TenantPackageDO> getTenantPackagePage(TenantPackagePageReqVO pageReqVO) {
        return tenantPackageMapper.selectPage(pageReqVO);
    }

    @Override
    public TenantPackageDO validTenantPackage(Long id) {
        TenantPackageDO tenantPackage = tenantPackageMapper.selectById(id);
        if (tenantPackage == null) {
            throw exception(TENANT_PACKAGE_NOT_EXISTS);
        }
        if (tenantPackage.getStatus().equals(CommonStatusEnum.DISABLE.getStatus())) {
            throw exception(TENANT_PACKAGE_DISABLE, tenantPackage.getName());
        }
        return tenantPackage;
    }

    @Override
    public List<TenantPackageDO> getTenantPackageListByStatus(Integer status) {
        return tenantPackageMapper.selectListByStatus(status);
    }


    @VisibleForTesting
    void validateTenantPackageNameUnique(Long id, String name) {
        if (StrUtil.isBlank(name)) {
            return;
        }
        TenantPackageDO tenantPackage = tenantPackageMapper.selectByName(name);
        if (tenantPackage == null) {
            return;
        }
        // if id It is empty, which means you don't need to compare whether it is the same id Users
        if (id == null) {
            throw exception(TENANT_PACKAGE_NAME_DUPLICATE);
        }
        if (!tenantPackage.getId().equals(id)) {
            throw exception(TENANT_PACKAGE_NAME_DUPLICATE);
        }
    }

}
