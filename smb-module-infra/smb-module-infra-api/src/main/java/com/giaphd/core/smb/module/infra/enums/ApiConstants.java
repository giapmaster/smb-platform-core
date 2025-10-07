package com.giaphd.core.smb.module.infra.enums;

import com.giaphd.core.smb.framework.common.enums.RpcConstants;

/**
 * API related constants
 *
 */
public class ApiConstants {

    /**
     * Service name
     *
     * Note: ensure this matches spring.application.name
     */
    public static final String NAME = "infra-server";

    public static final String PREFIX = RpcConstants.RPC_API_PREFIX + "/infra";

    public static final String VERSION = "1.0.0";

}
