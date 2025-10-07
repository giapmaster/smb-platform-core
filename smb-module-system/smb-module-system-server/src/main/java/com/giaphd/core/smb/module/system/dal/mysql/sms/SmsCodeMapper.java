package com.giaphd.core.smb.module.system.dal.mysql.sms;

import org.apache.ibatis.annotations.Mapper;

import com.giaphd.core.smb.framework.mybatis.core.mapper.BaseMapperX;
import com.giaphd.core.smb.framework.mybatis.core.query.QueryWrapperX;
import com.giaphd.core.smb.module.system.dal.dataobject.sms.SmsCodeDO;

@Mapper
public interface SmsCodeMapper extends BaseMapperX<SmsCodeDO> {

    /**
     * Obtain the last mobile phone verification code for your mobile phone number
     *
     * @param mobile Phone number
     * @param scene Send scene, optional
     * @param code Verification code Optional
     * @return handmachineVerification code
     */
    default SmsCodeDO selectLastByMobile(String mobile, String code, Integer scene) {
        return selectOne(new QueryWrapperX<SmsCodeDO>()
                .eq("mobile", mobile)
                .eqIfPresent("scene", scene)
                .eqIfPresent("code", code)
                .orderByDesc("id")
                .limitN(1));
    }

}
