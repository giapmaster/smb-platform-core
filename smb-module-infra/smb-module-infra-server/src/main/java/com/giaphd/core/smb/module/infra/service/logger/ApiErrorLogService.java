package com.giaphd.core.smb.module.infra.service.logger;

import com.giaphd.core.smb.framework.common.biz.infra.logger.dto.ApiErrorLogCreateReqDTO;
import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.infra.controller.admin.logger.vo.apierrorlog.ApiErrorLogPageReqVO;
import com.giaphd.core.smb.module.infra.dal.dataobject.logger.ApiErrorLogDO;

/**
 * API error log service contract.
 *
 * @author Taro path source code
 */
public interface ApiErrorLogService {

    /**
     * Create a new API error log record.
     *
     * @param createReqDTO error log payload
     */
    void createApiErrorLog(ApiErrorLogCreateReqDTO createReqDTO);

    /**
     * Retrieve API error logs with pagination.
     *
     * @param pageReqVO pagination query parameters
     * @return paginated API error logs
     */
    PageResult<ApiErrorLogDO> getApiErrorLogPage(ApiErrorLogPageReqVO pageReqVO);

    /**
     * Mark the specified API error log as processed.
     *
     * @param id            log identifier
     * @param processStatus processing status value
     * @param processUserId user who processed the record
     */
    void updateApiErrorLogProcess(Long id, Integer processStatus, Long processUserId);

    /**
     * Clean up error logs that are older than the provided number of days.
     *
     * @param exceedDay   number of days before which data should be deleted
     * @param deleteLimit maximum number of rows to delete in one batch
     */
    Integer cleanErrorLog(Integer exceedDay, Integer deleteLimit);

}
