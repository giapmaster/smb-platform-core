package com.giaphd.core.smb.module.system.framework.operatelog.core;

import org.springframework.stereotype.Component;

import com.giaphd.core.smb.framework.dict.core.DictFrameworkUtils;
import com.giaphd.core.smb.module.system.enums.DictTypeConstants;
import com.mzt.logapi.service.IParseFunction;

import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * Industry {@link IParseFunction} Implementation Class
 *
 * @author HUIHUI
 */
@Component
@Slf4j
public class SexParseFunction implements IParseFunction {

    public static final String NAME = "getSex";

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
        return DictFrameworkUtils.parseDictDataLabel(DictTypeConstants.USER_SEX, value.toString());
    }

}
