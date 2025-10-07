package com.giaphd.core.smb.module.infra.service.config;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.infra.controller.admin.config.vo.ConfigPageReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.config.vo.ConfigSaveReqVO;
import com.giaphd.core.smb.module.infra.dal.dataobject.config.ConfigDO;

import java.util.List;

/**
 * Parameter configuration service contract.
 */
public interface ConfigService {

    /**
     * Create a parameter configuration.
     */
    Long createConfig(ConfigSaveReqVO createReqVO);

    /**
     * Update a parameter configuration.
     */
    void updateConfig(ConfigSaveReqVO updateReqVO);

    /**
     * Delete a parameter configuration.
     */
    void deleteConfig(Long id);

    /**
     * Delete multiple parameter configurations.
     */
    void deleteConfigList(List<Long> ids);

    /**
     * Retrieve a parameter configuration.
     */
    ConfigDO getConfig(Long id);

    /**
     * Retrieve a parameter configuration by key.
     */
    ConfigDO getConfigByKey(String key);

    /**
     * Query parameter configurations with pagination.
     */
    PageResult<ConfigDO> getConfigPage(ConfigPageReqVO pageReqVO);

}
