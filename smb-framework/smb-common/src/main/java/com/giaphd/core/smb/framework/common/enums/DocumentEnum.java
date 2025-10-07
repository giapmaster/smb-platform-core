package com.giaphd.core.smb.framework.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Helpful documentation links referenced by the platform.
 */
@Getter
@AllArgsConstructor
public enum DocumentEnum {

    REDIS_INSTALL("https://gitee.com/zhijiantianya/ruoyi-vue-pro/issues/I4VCSJ", "Redis installation guide"),
    TENANT("https://doc.iocoder.cn", "SaaS tenant documentation");

    private final String url;
    private final String memo;

}

