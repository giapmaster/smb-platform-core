package com.giaphd.core.smb.module.system.dal.mysql.oauth2;

import org.apache.ibatis.annotations.Mapper;

import com.giaphd.core.smb.framework.mybatis.core.mapper.BaseMapperX;
import com.giaphd.core.smb.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.giaphd.core.smb.module.system.dal.dataobject.oauth2.OAuth2RefreshTokenDO;

@Mapper
public interface OAuth2RefreshTokenMapper extends BaseMapperX<OAuth2RefreshTokenDO> {

    default int deleteByRefreshToken(String refreshToken) {
        return delete(new LambdaQueryWrapperX<OAuth2RefreshTokenDO>()
                .eq(OAuth2RefreshTokenDO::getRefreshToken, refreshToken));
    }

    @TenantIgnore // Get token When you are ignoring the tenant number。The reason is: In some scenarios, it may not be passed tenant-id Request header, for example, file upload、Building block reports, etc.
    default OAuth2RefreshTokenDO selectByRefreshToken(String refreshToken) {
        return selectOne(OAuth2RefreshTokenDO::getRefreshToken, refreshToken);
    }

}
