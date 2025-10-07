package com.giaphd.core.smb.framework.common.enums;

/**
 * Shared constants for RPC service names and prefixes.
 */
public interface RpcConstants {

    /** Base prefix exposed by the RPC controllers. */
    String RPC_API_PREFIX = "/rpc-api";

    /** Primary system-service name registered with discovery. */
    String SYSTEM_NAME = "system-server";

    /** Path prefix for system-service RPC endpoints. */
    String SYSTEM_PREFIX = RPC_API_PREFIX + "/system";

    /** Infra-service name registered with discovery. */
    String INFRA_NAME = "infra-server";
    /** Path prefix for infra-service RPC endpoints. */
    String INFRA_PREFIX = RPC_API_PREFIX + "/infra";

}

