package com.giaphd.core.smb.module.system.service.logger;

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.module.system.api.logger.dto.LoginLogCreateReqDTO;
import com.giaphd.core.smb.module.system.controller.admin.logger.vo.loginlog.LoginLogPageReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.logger.LoginLogDO;
import com.giaphd.core.smb.module.system.dal.mysql.logger.LoginLogMapper;

import jakarta.annotation.Resource;

/**
 * Login log Service accomplish
 */
@Service
@Validated
public class LoginLogServiceImpl implements LoginLogService {

    @Resource
    private LoginLogMapper loginLogMapper;

    @Override
    public PageResult<LoginLogDO> getLoginLogPage(LoginLogPageReqVO pageReqVO) {
        return loginLogMapper.selectPage(pageReqVO);
    }

    @Override
    public void createLoginLog(LoginLogCreateReqDTO reqDTO) {
        LoginLogDO loginLog = BeanUtils.toBean(reqDTO, LoginLogDO.class);
        loginLogMapper.insert(loginLog);
    }

}
