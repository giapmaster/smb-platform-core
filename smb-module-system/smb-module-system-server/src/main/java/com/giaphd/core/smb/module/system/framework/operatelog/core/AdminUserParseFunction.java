package com.giaphd.core.smb.module.system.framework.operatelog.core;

import org.springframework.stereotype.Component;

import com.giaphd.core.smb.module.system.dal.dataobject.user.AdminUserDO;
import com.giaphd.core.smb.module.system.service.user.AdminUserService;
import com.mzt.logapi.service.IParseFunction;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;

/**
 * Administrator's name {@link IParseFunction} Implementation Class
 *
 * @author HUIHUI
 */
@Slf4j
@Component
public class AdminUserParseFunction implements IParseFunction {

    public static final String NAME = "getAdminUserById";

    @Resource
    private AdminUserService adminUserService;

    @Override
    public String functionName() {
        return NAME;
    }

    @Override
    public String apply(Object value) {
        if (StrUtil.isEmptyIfStr(value)) {
            return "";
        }

        // Get user information
        AdminUserDO user = adminUserService.getUser(Convert.toLong(value));
        if (user == null) {
            log.warn("[apply][Get users{{}}Empty", value);
            return "";
        }
        // Return to format Taro path source code(13888888888)
        String nickname = user.getNickname();
        if (StrUtil.isEmpty(user.getMobile())) {
            return nickname;
        }
        return StrUtil.format("{}({})", nickname, user.getMobile());
    }

}
