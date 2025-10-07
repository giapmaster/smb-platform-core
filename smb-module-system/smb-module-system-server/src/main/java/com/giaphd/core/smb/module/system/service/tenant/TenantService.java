package com.giaphd.core.smb.module.system.service.tenant;

import java.util.List;
import java.util.Set;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.framework.tenant.core.context.TenantContextHolder;
import com.giaphd.core.smb.module.system.controller.admin.tenant.vo.tenant.TenantPageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.tenant.vo.tenant.TenantSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.tenant.TenantDO;
import com.giaphd.core.smb.module.system.service.tenant.handler.TenantInfoHandler;
import com.giaphd.core.smb.module.system.service.tenant.handler.TenantMenuHandler;

import jakarta.validation.Valid;

/**
 * Tenant Service interface
 *
 * @author Taro path source code
 */
public interface TenantService {

    /**
     * createTenant
     *
     * @param createReqVO Create information
     * @return serial number
     */
    Long createTenant(@Valid TenantSaveReqVO createReqVO);

    /**
     * renewTenant
     *
     * @param updateReqVO Update information
     */
    void updateTenant(@Valid TenantSaveReqVO updateReqVO);

    /**
     * renewTenantofRolemenu
     *
     * @param tenantId Tenantserial number
     * @param menuIds  menuserial numberArray
     */
    void updateTenantRoleMenu(Long tenantId, Set<Long> menuIds);

    /**
     * deleteTenant
     *
     * @param id serial number
     */
    void deleteTenant(Long id);

    /**
     * Batch DeleteTenant
     *
     * @param ids serial numberArray
     */
    void deleteTenantList(List<Long> ids);

    /**
     * getTenant
     *
     * @param id serial number
     * @return Tenant
     */
    TenantDO getTenant(Long id);

    /**
     * getTenantPagination
     *
     * @param pageReqVO Pagination query
     * @return TenantPagination
     */
    PageResult<TenantDO> getTenantPage(TenantPageReqVO pageReqVO);

    /**
     * getnameCorrespondingTenant
     *
     * @param name Tenantname
     * @return Tenant
     */
    TenantDO getTenantByName(String name);

    /**
     * getdomain nameCorrespondingTenant
     *
     * @param website domain name
     * @return Tenant
     */
    TenantDO getTenantByWebsite(String website);

    /**
     * getuseSpecifysetmealofTenantquantity
     *
     * @param packageId Tenantsetmealserial number
     * @return Tenantquantity
     */
    Long getTenantCountByPackageId(Long packageId);

    /**
     * getuseSpecifysetmealofTenantArray
     *
     * @param packageId Tenantsetmealserial number
     * @return TenantArray
     */
    List<TenantDO> getTenantListByPackageId(Long packageId);

    /**
     * getSpecifystateofTenantList
     *
     * @param status state
     * @return TenantList
     */
    List<TenantDO> getTenantListByStatus(Integer status);

    /**
     * conductTenantofinformationdeal withlogicEdit
     * in，Tenantserial numberfrom {@link TenantContextHolder} Get in context
     *
     * @param handler processor
     */
    void handleTenantInfo(TenantInfoHandler handler);

    /**
     * conductTenantMenudeal withlogicEdit
     * in，Tenantserial numberfrom {@link TenantContextHolder} Get in context
     *
     * @param handler processor
     */
    void handleTenantMenu(TenantMenuHandler handler);

    /**
     * getPlacehaveTenant
     *
     * @return Tenantserial numberArray
     */
    List<Long> getTenantIdList();

    /**
     * checkTenantwhethercombineLaw
     *
     * @param id Tenantserial number
     */
    void validTenant(Long id);

}
