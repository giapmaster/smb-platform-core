package com.giaphd.core.smb.module.system.service.tenant.handler;

import com.giaphd.core.smb.module.system.dal.dataobject.tenant.TenantDO;

/**
 * Tenant information processing
 * Purpose: minimize the coupling of tenant logic into the system
 *
 * @author Taro path source code
 */
public interface TenantInfoHandler {

    /**
     * Perform relevant logic based on incoming tenant information
     * For example, when creating a user, the maximum account quota is exceeded
     *
     * @param tenant Tenant information
     */
    void handle(TenantDO tenant);

}
