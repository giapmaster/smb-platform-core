package com.giaphd.core.smb.module.system.dal.mysql.sms;

import org.apache.ibatis.annotations.Mapper;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.framework.mybatis.core.mapper.BaseMapperX;
import com.giaphd.core.smb.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.giaphd.core.smb.module.system.controller.admin.sms.vo.log.SmsLogPageReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.sms.SmsLogDO;

@Mapper
public interface SmsLogMapper extends BaseMapperX<SmsLogDO> {

    default PageResult<SmsLogDO> selectPage(SmsLogPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SmsLogDO>()
                .eqIfPresent(SmsLogDO::getChannelId, reqVO.getChannelId())
                .eqIfPresent(SmsLogDO::getTemplateId, reqVO.getTemplateId())
                .likeIfPresent(SmsLogDO::getMobile, reqVO.getMobile())
                .eqIfPresent(SmsLogDO::getSendStatus, reqVO.getSendStatus())
                .betweenIfPresent(SmsLogDO::getSendTime, reqVO.getSendTime())
                .eqIfPresent(SmsLogDO::getReceiveStatus, reqVO.getReceiveStatus())
                .betweenIfPresent(SmsLogDO::getReceiveTime, reqVO.getReceiveTime())
                .orderByDesc(SmsLogDO::getId));
    }

    default SmsLogDO selectByApiSerialNo(String apiSerialNo) {
        return selectOne(SmsLogDO::getApiSerialNo, apiSerialNo);
    }

}
