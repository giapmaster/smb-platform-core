package com.giaphd.core.smb.framework.tenant.core.service;

import java.util.List;

/**
 * Defines the contract for retrieving tenant information inside the framework.
 */
public interface TenantFrameworkService {

    /**
     * Obtain the identifiers of all tenants.
     *
     * @return tenant id collection
     */
    List<Long> getTenantIds();

    /**
     * Validate that the specified tenant is allowed to operate.
     *
     * @param id tenant identifier
     */
    void validTenant(Long id);

}
