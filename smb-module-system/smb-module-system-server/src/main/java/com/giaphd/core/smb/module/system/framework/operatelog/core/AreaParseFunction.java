package com.giaphd.core.smb.module.system.framework.operatelog.core;

import org.springframework.stereotype.Component;

import com.giaphd.core.smb.framework.ip.core.utils.AreaUtils;
import com.mzt.logapi.service.IParseFunction;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * Place name {@link IParseFunction} Implementation Class
 *
 * @author HUIHUI
 */
@Slf4j
@Component
public class AreaParseFunction implements IParseFunction {

    public static final String NAME = "getArea";

    @Override
    public boolean executeBefore() {
        return true; // Convert the value first and then compare
    }

    @Override
    public String functionName() {
        return NAME;
    }

    @Override
    public String apply(Object value) {
        if (StrUtil.isEmptyIfStr(value)) {
            return "";
        }
        return AreaUtils.format(Convert.toInt(value));
    }

}
