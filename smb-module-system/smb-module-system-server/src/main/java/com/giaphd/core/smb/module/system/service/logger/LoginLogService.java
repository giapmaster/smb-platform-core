package com.giaphd.core.smb.module.system.service.logger;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.api.logger.dto.LoginLogCreateReqDTO;
import com.giaphd.core.smb.module.system.controller.admin.logger.vo.loginlog.LoginLogPageReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.logger.LoginLogDO;

import jakarta.validation.Valid;

/**
 * Login log Service interface
 */
public interface LoginLogService {

    /**
     * getLogin logPagination
     *
     * @param pageReqVO Pagination conditions
     * @return Login logPagination
     */
    PageResult<LoginLogDO> getLoginLogPage(LoginLogPageReqVO pageReqVO);

    /**
     * createLogin log
     *
     * @param reqDTO Log information
     */
    void createLoginLog(@Valid LoginLogCreateReqDTO reqDTO);

}
