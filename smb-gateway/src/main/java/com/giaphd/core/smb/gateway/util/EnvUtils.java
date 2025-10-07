package com.giaphd.core.smb.gateway.util;

import cn.hutool.core.net.NetUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.http.HttpHeaders;

import java.util.Objects;

/**
 * Environment Utils
 *
 * copy from the EnvUtils class of yudao-spring-boot-starter-env
 *
 */
public class EnvUtils {

    private static final String HEADER_TAG = "tag";

    public static final String HOST_NAME_VALUE = "${HOSTNAME}";

    public static String getTag(HttpHeaders headers) {
        String tag = headers.getFirst(HEADER_TAG);
    // If the request contains "${HOSTNAME}", resolve it to the local host name
    // Purpose: special logic to work around IDEA Rest Client not supporting environment variable expansion,
    // so let the server perform the resolution
    return Objects.equals(tag, HOST_NAME_VALUE) ? getHostName() : tag;
    }

    public static String getTag(ServiceInstance instance) {
        return instance.getMetadata().get(HEADER_TAG);
    }

    public static String getHostName() {
        return StrUtil.blankToDefault(NetUtil.getLocalHostName(), IdUtil.fastSimpleUUID());
    }

}
