package com.giaphd.core.smb.module.infra.job.logger;

import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.giaphd.core.smb.module.infra.service.logger.ApiAccessLogService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 * Physical deletion N The access log from a few days ago Job
 *
 * @author j-sentinel
 */
@Component
@Slf4j
public class AccessLogCleanJob {

    @Resource
    private ApiAccessLogService apiAccessLogService;

    /**
     * Clean up more than (14) days' log
     */
    private static final Integer JOB_CLEAN_RETAIN_DAY = 14;

    /**
     * The number of pieces of each deletion interval may cause excessive pressure on the database if the value is too high.
     */
    private static final Integer DELETE_LIMIT = 100;

    @XxlJob("accessLogCleanJob")
    @TenantIgnore
    public void execute() {
        Integer count = apiAccessLogService.cleanAccessLog(JOB_CLEAN_RETAIN_DAY, DELETE_LIMIT);
        log.info("[execute][Timely clean up the number of access logs ({}) indivual]", count);
    }

}
