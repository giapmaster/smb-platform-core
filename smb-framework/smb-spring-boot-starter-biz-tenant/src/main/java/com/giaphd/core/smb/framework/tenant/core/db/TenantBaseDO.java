package com.giaphd.core.smb.framework.tenant.core.db;

import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Base data object that carries tenant information.
 */
@Data
@EqualsAndHashCode(callSuper = true)
public abstract class TenantBaseDO extends BaseDO {

    /**
     * Tenant identifier.
     */
    private Long tenantId;

}
