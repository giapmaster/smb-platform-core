package com.giaphd.core.smb.module.infra.framework.file.core.client;

import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * Abstract class of file client, providing template methods, reducing redundant code of subclasses
 *
 * @author Taro path source code
 */
@Slf4j
public abstract class AbstractFileClient<Config extends FileClientConfig> implements FileClient {

    /**
     * Configuration number
     */
    private final Long id;
    /**
     * File configuration
     */
    protected Config config;

    public AbstractFileClient(Long id, Config config) {
        this.id = id;
        this.config = config;
    }

    /**
     * initialization
     */
    public final void init() {
        doInit();
        log.debug("[init][Configuration({}) initializationå®Œæˆ]", config);
    }

    /**
     * è‡ªå®šä¹‰initialization
     */
    protected abstract void doInit();

    public final void refresh(Config config) {
        // Determine whether to update
        if (config.equals(this.config)) {
            return;
        }
        log.info("[refresh][Configuration({})å‘ç”Ÿå˜åŒ–ï¼Œé‡æ–°initialization]", config);
        this.config = config;
        // initialization
        this.init();
    }

    @Override
    public Long getId() {
        return id;
    }

    /**
     * Format the file URL Access address
     * Use scenarios:localã€ftpã€db,pass FileController of getFile To get the file content
     *
     * @param domain Custom domain name
     * @param path File path
     * @return URL Access address
     */
    protected String formatFileUrl(String domain, String path) {
        return StrUtil.format("{}/admin-api/infra/file/{}/get/{}", domain, getId(), path);
    }

}

