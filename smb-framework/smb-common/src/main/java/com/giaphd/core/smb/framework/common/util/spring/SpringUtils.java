package com.giaphd.core.smb.framework.common.util.spring;

import cn.hutool.extra.spring.SpringUtil;

import java.util.Objects;

/** Spring Utils. */
public class SpringUtils extends SpringUtil {

    /** is Prod method. */
    public static boolean isProd() {
        String activeProfile = getActiveProfile();
        return Objects.equals("prod", activeProfile);
    }

}



