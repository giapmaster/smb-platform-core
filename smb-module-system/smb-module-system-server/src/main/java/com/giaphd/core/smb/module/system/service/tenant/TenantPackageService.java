package com.giaphd.core.smb.module.system.service.tenant;

import java.util.List;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.controller.admin.tenant.vo.packages.TenantPackagePageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.tenant.vo.packages.TenantPackageSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.tenant.TenantPackageDO;

import jakarta.validation.Valid;

/**
 * Tenant package Service interface
 *
 * @author Taro path source code
 */
public interface TenantPackageService {

    /**
     * createTenant package
     *
     * @param createReqVO Create information
     * @return serial number
     */
    Long createTenantPackage(@Valid TenantPackageSaveReqVO createReqVO);

    /**
     * renewTenant package
     *
     * @param updateReqVO Update information
     */
    void updateTenantPackage(@Valid TenantPackageSaveReqVO updateReqVO);

    /**
     * deleteTenant package
     *
     * @param id serial number
     */
    void deleteTenantPackage(Long id);

    /**
     * Batch DeleteTenant package
     *
     * @param ids serial numberArray
     */
    void deleteTenantPackageList(List<Long> ids);

    /**
     * getTenant package
     *
     * @param id serial number
     * @return Tenant package
     */
    TenantPackageDO getTenantPackage(Long id);

    /**
     * getTenant packagePagination
     *
     * @param pageReqVO Pagination query
     * @return Tenant packagePagination
     */
    PageResult<TenantPackageDO> getTenantPackagePage(TenantPackagePageReqVO pageReqVO);

    /**
     * checkTenant package
     *
     * @param id serial number
     * @return Tenant package
     */
    TenantPackageDO validTenantPackage(Long id);

    /**
     * getSpecifystateofTenant packageList
     *
     * @param status state
     * @return Tenant package
     */
    List<TenantPackageDO> getTenantPackageListByStatus(Integer status);

}
