/**
 * Multi-tenancy support spans the following layers:
 * 1. DB: implemented with the MyBatis Plus multi-tenant features.
 * 2. Redis: isolates data by appending the tenant id to Redis keys.
 * 3. Web: reads the tenant-id header from HTTP requests and stores it in the tenant context.
 * 4. Security: verifies whether the logged-in user is allowed to access another tenant's data.
 * 5. Job: each JobHandler runs once per tenant so that execution is isolated.
 * 6. MQ: producers attach the tenant-id header; consumers restore it into the tenant context.
 * 7. Async: ThreadLocal values must flow across threads, implemented via Alibaba's TransmittableThreadLocal.
 *    1) Spring Async: {@link com.giaphd.core.smb.framework.quartz.config.SmbAsyncAutoConfiguration#threadPoolTaskExecutorBeanPostProcessor()}.
 *    2) Spring Security: see {@link com.giaphd.core.smb.framework.security.core.context.TransmittableThreadLocalSecurityContextHolderStrategy}
 *       and {@link com.giaphd.core.smb.framework.security.config.SmbSecurityAutoConfiguration#securityContextHolderMethodInvokingFactoryBean()}.
 */
package com.giaphd.core.smb.framework.tenant;


