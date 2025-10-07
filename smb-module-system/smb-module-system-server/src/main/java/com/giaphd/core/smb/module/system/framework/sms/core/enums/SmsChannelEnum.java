package com.giaphd.core.smb.module.system.framework.sms.core.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * SMS channel enumeration
 *
 * @author zzf
 * @since 2021/1/25 10:56
 */
@Getter
@AllArgsConstructor
public enum SmsChannelEnum {

    DEBUG_DING_TALK("DEBUG_DING_TALK", "debug(Nail)"),
    ALIYUN("ALIYUN", "Alibaba Cloud"),
    TENCENT("TENCENT", "Tencent Cloud"),
    HUAWEI("HUAWEI", "Huawei Cloud"),
    QINIU("QINIU", "Qiniu Cloud"),
    ;

    /**
     * coding
     */
    private final String code;
    /**
     * name
     */
    private final String name;

    public static SmsChannelEnum getByCode(String code) {
        return ArrayUtil.firstMatch(o -> o.getCode().equals(code), values());
    }

}

