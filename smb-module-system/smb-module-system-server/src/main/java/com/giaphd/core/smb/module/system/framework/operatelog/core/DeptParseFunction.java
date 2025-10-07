package com.giaphd.core.smb.module.system.framework.operatelog.core;

import org.springframework.stereotype.Component;

import com.giaphd.core.smb.module.system.dal.dataobject.dept.DeptDO;
import com.giaphd.core.smb.module.system.service.dept.DeptService;
import com.mzt.logapi.service.IParseFunction;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;

/**
 * Department name {@link IParseFunction} Implementation Class
 *
 * @author HUIHUI
 */
@Slf4j
@Component
public class DeptParseFunction implements IParseFunction {

    public static final String NAME = "getDeptById";

    @Resource
    private DeptService deptService;

    @Override
    public String functionName() {
        return NAME;
    }

    @Override
    public String apply(Object value) {
        if (StrUtil.isEmptyIfStr(value)) {
            return "";
        }

        // Obtain department information
        DeptDO dept = deptService.getDept(Convert.toLong(value));
        if (dept == null) {
            log.warn("[apply][Obtaining Department{{}}Empty", value);
            return "";
        }
        return dept.getName();
    }

}
