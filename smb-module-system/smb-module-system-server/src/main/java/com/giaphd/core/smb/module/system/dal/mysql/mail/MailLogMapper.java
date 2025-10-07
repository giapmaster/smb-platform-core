package com.giaphd.core.smb.module.system.dal.mysql.mail;

import org.apache.ibatis.annotations.Mapper;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.framework.mybatis.core.mapper.BaseMapperX;
import com.giaphd.core.smb.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.giaphd.core.smb.framework.mybatis.core.util.MyBatisUtils;
import com.giaphd.core.smb.module.system.controller.admin.mail.vo.log.MailLogPageReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.mail.MailLogDO;

import cn.hutool.core.util.StrUtil;

@Mapper
public interface MailLogMapper extends BaseMapperX<MailLogDO> {

    default PageResult<MailLogDO> selectPage(MailLogPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MailLogDO>()
                .eqIfPresent(MailLogDO::getUserId, reqVO.getUserId())
                .eqIfPresent(MailLogDO::getUserType, reqVO.getUserType())
                .eqIfPresent(MailLogDO::getAccountId, reqVO.getAccountId())
                .eqIfPresent(MailLogDO::getTemplateId, reqVO.getTemplateId())
                .eqIfPresent(MailLogDO::getSendStatus, reqVO.getSendStatus())
                .betweenIfPresent(MailLogDO::getSendTime, reqVO.getSendTime())
                .apply(StrUtil.isNotBlank(reqVO.getToMail()),
                        MyBatisUtils.findInSet("to_mails", reqVO.getToMail()))
                .orderByDesc(MailLogDO::getId));
    }

}
