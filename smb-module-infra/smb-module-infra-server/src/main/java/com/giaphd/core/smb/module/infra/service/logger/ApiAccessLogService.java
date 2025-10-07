package com.giaphd.core.smb.module.infra.service.logger;

import com.giaphd.core.smb.framework.common.biz.infra.logger.dto.ApiAccessLogCreateReqDTO;
import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.infra.controller.admin.logger.vo.apiaccesslog.ApiAccessLogPageReqVO;
import com.giaphd.core.smb.module.infra.dal.dataobject.logger.ApiAccessLogDO;

/**
 * API access log service contract.
 *
 * @author Taro path source code
 */
public interface ApiAccessLogService {

    /**
     * Create a new API access log entry.
     *
     * @param createReqDTO access log payload
     */
    void createApiAccessLog(ApiAccessLogCreateReqDTO createReqDTO);

    /**
     * Retrieve API access logs with pagination.
     *
     * @param pageReqVO pagination request parameters
     * @return paginated API access logs
     */
    PageResult<ApiAccessLogDO> getApiAccessLogPage(ApiAccessLogPageReqVO pageReqVO);

    /**
     * Remove access logs that are older than the specified number of days.
     *
     * @param exceedDay   number of days before deletion kicks in
     * @param deleteLimit maximum batch size for each deletion
     */
    Integer cleanAccessLog(Integer exceedDay, Integer deleteLimit);

}
