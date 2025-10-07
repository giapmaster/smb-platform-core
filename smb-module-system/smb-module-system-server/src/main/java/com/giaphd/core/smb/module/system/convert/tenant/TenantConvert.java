package com.giaphd.core.smb.module.system.convert.tenant;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.giaphd.core.smb.module.system.controller.admin.tenant.vo.tenant.TenantSaveReqVO;
import com.giaphd.core.smb.module.system.controller.admin.user.vo.user.UserSaveReqVO;

/**
 * Tenant Convert
 *
 * @author Taro path source code
 */
@Mapper
public interface TenantConvert {

    TenantConvert INSTANCE = Mappers.getMapper(TenantConvert.class);

    default UserSaveReqVO convert02(TenantSaveReqVO bean) {
        UserSaveReqVO reqVO = new UserSaveReqVO();
        reqVO.setUsername(bean.getUsername());
        reqVO.setPassword(bean.getPassword());
        reqVO.setNickname(bean.getContactName()).setMobile(bean.getContactMobile());
        return reqVO;
    }

}
