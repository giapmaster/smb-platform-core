package com.giaphd.core.smb.framework.tenant.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Multi-tenant configuration properties.
 */
@ConfigurationProperties(prefix = "smb.tenant")
@Data
public class TenantProperties {

    /**
     * Whether the tenant feature is enabled by default.
     */
    private static final Boolean ENABLE_DEFAULT = true;

    /**
     * Whether tenant isolation is enabled.
     */
    private Boolean enable = ENABLE_DEFAULT;

    /**
     * Requests that should bypass tenant isolation.
     *
     * By default each request must include a tenant-id header, but callbacks such as SMS or payment webhooks do not need it.
     */
    private Set<String> ignoreUrls = new HashSet<>();

    /**
     * Requests that should ignore cross-tenant access checks.
     *
     * Some personal-information endpoints cannot be retrieved across tenants, so we prevent tenant switching for them.
     */
    private Set<String> ignoreVisitUrls = Collections.emptySet();

    /**
     * Tables that should bypass tenant isolation.
     *
     * All tables are multi-tenant by default, so remember to add a tenant_id column otherwise.
     */
    private Set<String> ignoreTables = Collections.emptySet();

    /**
     * Spring Cache caches that should bypass tenant isolation.
     *
     * Caches are multi-tenant by default, so remember to add a tenant_id dimension when needed.
     */
    private Set<String> ignoreCaches = Collections.emptySet();

}
