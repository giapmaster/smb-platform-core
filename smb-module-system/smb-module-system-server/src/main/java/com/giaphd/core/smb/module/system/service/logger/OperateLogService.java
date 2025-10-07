package com.giaphd.core.smb.module.system.service.logger;

import com.giaphd.core.smb.framework.common.biz.system.logger.dto.OperateLogCreateReqDTO;
import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.api.logger.dto.OperateLogPageReqDTO;
import com.giaphd.core.smb.module.system.controller.admin.logger.vo.operatelog.OperateLogPageReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.logger.OperateLogDO;

/**
 * Operation log Service interface
 *
 * @author Taro path source code
 */
public interface OperateLogService {

    /**
     * rememberrecordOperation log
     *
     * @param createReqDTO Create a request
     */
    void createOperateLog(OperateLogCreateReqDTO createReqDTO);

    /**
     * getOperation logPagination list
     *
     * @param pageReqVO Pagination conditions
     * @return Operation logPagination list
     */
    PageResult<OperateLogDO> getOperateLogPage(OperateLogPageReqVO pageReqVO);

    /**
     * getOperation logPagination list
     *
     * @param pageReqVO Pagination conditions
     * @return Operation logPagination list
     */
    PageResult<OperateLogDO> getOperateLogPage(OperateLogPageReqDTO pageReqVO);

}
