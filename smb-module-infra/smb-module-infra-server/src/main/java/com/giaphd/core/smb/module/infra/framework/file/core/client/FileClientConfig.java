package com.giaphd.core.smb.module.infra.framework.file.core.client;

import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * File client configuration
 * Clients with different implementations require different configurations and are defined through subclasses.
 *
 * @author Taro path source code
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS)
// @JsonTypeInfo The function of annotation,Jackson Polymorphic
// 1. When serializing the database to the time, add @class propertyã€‚
// 2. When deserializing to memory objects, @class propertyï¼Œå¯ä»¥åˆ›å»ºå‡ºæ­£ç¡®çš„ç±»åž‹
public interface FileClientConfig {
}

