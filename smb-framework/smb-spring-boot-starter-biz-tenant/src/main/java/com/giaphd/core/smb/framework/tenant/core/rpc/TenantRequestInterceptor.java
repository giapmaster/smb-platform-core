package com.giaphd.core.smb.framework.tenant.core.rpc;

import com.giaphd.core.smb.framework.tenant.core.context.TenantContextHolder;
import com.giaphd.core.smb.framework.web.core.util.WebFrameworkUtils;
import feign.RequestInterceptor;
import feign.RequestTemplate;

import static com.giaphd.core.smb.framework.web.core.util.WebFrameworkUtils.HEADER_TENANT_ID;

/**
 * Propagates the tenant id from {@link TenantContextHolder} to downstream Feign requests.
 */
public class TenantRequestInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate requestTemplate) {
        Long tenantId = TenantContextHolder.getTenantId();
        if (tenantId != null) {
            requestTemplate.header(HEADER_TENANT_ID, String.valueOf(tenantId));
        }
    }

}
