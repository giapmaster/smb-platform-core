package com.giaphd.core.smb.framework.tenant.core.mq.redis;

import cn.hutool.core.util.StrUtil;
import com.giaphd.core.smb.framework.mq.redis.core.interceptor.RedisMessageInterceptor;
import com.giaphd.core.smb.framework.mq.redis.core.message.AbstractRedisMessage;
import com.giaphd.core.smb.framework.tenant.core.context.TenantContextHolder;

import static com.giaphd.core.smb.framework.web.core.util.WebFrameworkUtils.HEADER_TENANT_ID;

/**
 * Redis message interceptor that propagates tenant information.
 */
public class TenantRedisMessageInterceptor implements RedisMessageInterceptor {

    @Override
    public void sendMessageBefore(AbstractRedisMessage message) {
        Long tenantId = TenantContextHolder.getTenantId();
        if (tenantId != null) {
            message.addHeader(HEADER_TENANT_ID, tenantId.toString());
        }
    }

    @Override
    public void consumeMessageBefore(AbstractRedisMessage message) {
        String tenantIdStr = message.getHeader(HEADER_TENANT_ID);
        if (StrUtil.isNotEmpty(tenantIdStr)) {
            TenantContextHolder.setTenantId(Long.valueOf(tenantIdStr));
        }
    }

    @Override
    public void consumeMessageAfter(AbstractRedisMessage message) {
        // Consumer entry points are independent, so clear the context once processing finishes.
        TenantContextHolder.clear();
    }

}
