package com.giaphd.core.smb.module.system.enums;

import com.giaphd.core.smb.framework.common.enums.RpcConstants;

/**
 * API Related enumerations
 *
 * @author Taro path source code
 */
public class ApiConstants {

    /**
     * Service name
     *
     * Note that it is necessary to ensure and spring.application.name Stay consistent
     */
    public static final String NAME = "system-server";

    public static final String PREFIX = RpcConstants.RPC_API_PREFIX +  "/system";

    public static final String VERSION = "1.0.0";

}
