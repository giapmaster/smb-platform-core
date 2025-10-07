package com.giaphd.core.smb.module.system.api.logger;

import static com.giaphd.core.smb.framework.common.pojo.CommonResult.success;

import org.springframework.context.annotation.Primary;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import com.giaphd.core.smb.framework.common.biz.system.logger.dto.OperateLogCreateReqDTO;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.module.system.api.logger.dto.OperateLogPageReqDTO;
import com.giaphd.core.smb.module.system.api.logger.dto.OperateLogRespDTO;
import com.giaphd.core.smb.module.system.dal.dataobject.logger.OperateLogDO;
import com.giaphd.core.smb.module.system.service.logger.OperateLogService;

import jakarta.annotation.Resource;

@RestController // supply RESTful API Interface, give Feign Call
@Validated
@Primary // because OperateLogCommonApi The existence of @Primary Bean
public class OperateLogApiImpl implements OperateLogApi {

    @Resource
    private OperateLogService operateLogService;

    @Override
    public CommonResult<Boolean> createOperateLog(OperateLogCreateReqDTO createReqDTO) {
        operateLogService.createOperateLog(createReqDTO);
        return success(true);
    }

    @Override
    public CommonResult<PageResult<OperateLogRespDTO>> getOperateLogPage(OperateLogPageReqDTO pageReqDTO) {
        PageResult<OperateLogDO> operateLogPage = operateLogService.getOperateLogPage(pageReqDTO);
        return success(BeanUtils.toBean(operateLogPage, OperateLogRespDTO.class));
    }

}
