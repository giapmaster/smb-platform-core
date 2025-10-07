package com.giaphd.core.smb.framework.tenant.core.context;

import cn.hutool.core.util.StrUtil;
import com.giaphd.core.smb.framework.common.enums.DocumentEnum;
import com.alibaba.ttl.TransmittableThreadLocal;

/**
 * Tenant context holder.
 */
public class TenantContextHolder {

    /**
     * Current tenant identifier.
     */
    private static final ThreadLocal<Long> TENANT_ID = new TransmittableThreadLocal<>();

    /**
     * Whether tenant isolation should be ignored.
     */
    private static final ThreadLocal<Boolean> IGNORE = new TransmittableThreadLocal<>();

    /**
     * Obtain the tenant identifier.
     *
     * @return tenant id
     */
    public static Long getTenantId() {
        return TENANT_ID.get();
    }

    /**
     * Obtain the tenant identifier or throw when it is missing.
     *
     * @return tenant id
     */
    public static Long getRequiredTenantId() {
        Long tenantId = getTenantId();
        if (tenantId == null) {
            throw new NullPointerException("TenantContextHolder does not contain a tenant id! See: "
                + DocumentEnum.TENANT.getUrl());
        }
        return tenantId;
    }

    public static void setTenantId(Long tenantId) {
        TENANT_ID.set(tenantId);
    }

    public static void setIgnore(Boolean ignore) {
        IGNORE.set(ignore);
    }

    /**
     * Determine whether tenant isolation is ignored for the current context.
     *
     * @return true when tenant isolation is ignored
     */
    public static boolean isIgnore() {
        return Boolean.TRUE.equals(IGNORE.get());
    }

    public static void clear() {
        TENANT_ID.remove();
        IGNORE.remove();
    }

}
