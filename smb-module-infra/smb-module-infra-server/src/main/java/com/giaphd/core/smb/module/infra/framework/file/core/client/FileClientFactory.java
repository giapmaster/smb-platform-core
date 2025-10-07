package com.giaphd.core.smb.module.infra.framework.file.core.client;

import com.giaphd.core.smb.module.infra.framework.file.core.enums.FileStorageEnum;

public interface FileClientFactory {

    /**
     * Obtain file client
     *
     * @param configId Configuration number
     * @return File Client
     */
    FileClient getFileClient(Long configId);

    /**
     * åˆ›å»ºFile Client
     *
     * @param configId Configuration number
     * @param storage Memory enumeration {@link FileStorageEnum}
     * @param config File configuration
     */
    <Config extends FileClientConfig> void createOrUpdateFileClient(Long configId, Integer storage, Config config);

}

