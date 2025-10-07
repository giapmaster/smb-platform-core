package com.giaphd.core.smb.module.infra.job.logger;

import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.giaphd.core.smb.module.infra.service.logger.ApiErrorLogService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 * Physical deletion N The error log from a day ago Job
 *
 * @author j-sentinel
 */
@Slf4j
@Component
public class ErrorLogCleanJob {

    @Resource
    private ApiErrorLogService apiErrorLogService;

    /**
     * Clean up more than (14) days' log
     */
    private static final Integer JOB_CLEAN_RETAIN_DAY = 14;

    /**
     * The number of pieces of each deletion interval may cause excessive pressure on the database if the value is too high.
     */
    private static final Integer DELETE_LIMIT = 100;

    @XxlJob("errorLogCleanJob")
    @TenantIgnore
    public void execute() {
        Integer count = apiErrorLogService.cleanErrorLog(JOB_CLEAN_RETAIN_DAY,DELETE_LIMIT);
        log.info("[execute][Number of timely cleaning error logs ({}) indivual]", count);
    }

}
