package com.giaphd.core.smb.module.system.service.tenant.handler;

import java.util.Set;

/**
 * Tenant menu processing
 * Purpose: minimize the coupling of tenant logic into the system
 *
 * @author Taro path source code
 */
public interface TenantMenuHandler {

    /**
     * Based on incoming tenant menu【Complete】List, perform relevant logic execution
     * For example, when returning to the assignable menu, you can remove the excess
     *
     * @param menuIds Menu List
     */
    void handle(Set<Long> menuIds);

}
