package com.giaphd.core.smb.module.infra.service.file;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.infra.controller.admin.file.vo.config.FileConfigPageReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.file.vo.config.FileConfigSaveReqVO;
import com.giaphd.core.smb.module.infra.dal.dataobject.file.FileConfigDO;
import com.giaphd.core.smb.module.infra.framework.file.core.client.FileClient;
import jakarta.validation.Valid;

import java.util.List;

/**
 * File storage configuration service contract.
 *
 * @author Taro path source code
 */
public interface FileConfigService {

    /**
     * Create a file storage configuration.
     *
     * @param createReqVO payload
     * @return identifier
     */
    Long createFileConfig(@Valid FileConfigSaveReqVO createReqVO);

    /**
     * Update an existing file storage configuration.
     *
     * @param updateReqVO payload
     */
    void updateFileConfig(@Valid FileConfigSaveReqVO updateReqVO);

    /**
     * Promote a configuration to the master storage.
     *
     * @param id identifier
     */
    void updateFileConfigMaster(Long id);

    /**
     * Delete a file storage configuration.
     *
     * @param id identifier
     */
    void deleteFileConfig(Long id);

    /**
     * Delete multiple file storage configurations.
     *
     * @param ids identifiers
     */
    void deleteFileConfigList(List<Long> ids);

    /**
     * Retrieve a single file storage configuration.
     *
     * @param id identifier
     * @return configuration data
     */
    FileConfigDO getFileConfig(Long id);

    /**
     * Query configurations with pagination.
     *
     * @param pageReqVO pagination query
     * @return paginated configurations
     */
    PageResult<FileConfigDO> getFileConfigPage(FileConfigPageReqVO pageReqVO);

    /**
     * Upload a sample file to verify that the configuration works.
     *
     * @param id identifier
     * @return file URL
     */
    String testFileConfig(Long id) throws Exception;

    /**
     * Retrieve the client for the specified configuration.
     *
     * @param id identifier
     * @return file client instance
     */
    FileClient getFileClient(Long id);

    /**
     * Retrieve the client for the master configuration.
     *
     * @return file client instance
     */
    FileClient getMasterFileClient();

}
