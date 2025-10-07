package com.giaphd.core.smb.module.system.service.logger;

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.giaphd.core.smb.framework.common.biz.system.logger.dto.OperateLogCreateReqDTO;
import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.module.system.api.logger.dto.OperateLogPageReqDTO;
import com.giaphd.core.smb.module.system.controller.admin.logger.vo.operatelog.OperateLogPageReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.logger.OperateLogDO;
import com.giaphd.core.smb.module.system.dal.mysql.logger.OperateLogMapper;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;

/**
 * Operation log Service Implementation Class
 *
 * @author Taro path source code
 */
@Service
@Validated
@Slf4j
public class OperateLogServiceImpl implements OperateLogService {

    @Resource
    private OperateLogMapper operateLogMapper;

    @Override
    public void createOperateLog(OperateLogCreateReqDTO createReqDTO) {
        OperateLogDO log = BeanUtils.toBean(createReqDTO, OperateLogDO.class);
        operateLogMapper.insert(log);
    }

    @Override
    public PageResult<OperateLogDO> getOperateLogPage(OperateLogPageReqVO pageReqVO) {
        return operateLogMapper.selectPage(pageReqVO);
    }

    @Override
    public PageResult<OperateLogDO> getOperateLogPage(OperateLogPageReqDTO pageReqDTO) {
        return operateLogMapper.selectPage(pageReqDTO);
    }

}
