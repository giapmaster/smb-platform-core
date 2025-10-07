package com.giaphd.core.smb.module.infra.service.db;

import com.giaphd.core.smb.module.infra.controller.admin.db.vo.DataSourceConfigSaveReqVO;
import com.giaphd.core.smb.module.infra.dal.dataobject.db.DataSourceConfigDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * Data source configuration service contract.
 *
 * @author Taro path source code
 */
public interface DataSourceConfigService {

    /**
     * Create a data source configuration.
     *
     * @param createReqVO payload
     * @return identifier
     */
    Long createDataSourceConfig(@Valid DataSourceConfigSaveReqVO createReqVO);

    /**
     * Update a data source configuration.
     *
     * @param updateReqVO payload
     */
    void updateDataSourceConfig(@Valid DataSourceConfigSaveReqVO updateReqVO);

    /**
     * Delete a data source configuration.
     *
     * @param id identifier
     */
    void deleteDataSourceConfig(Long id);

    /**
     * Delete multiple data source configurations.
     *
     * @param ids identifiers
     */
    void deleteDataSourceConfigList(List<Long> ids);

    /**
     * Fetch a single data source configuration.
     *
     * @param id identifier
     * @return configuration data
     */
    DataSourceConfigDO getDataSourceConfig(Long id);

    /**
     * Retrieve all data source configurations.
     *
     * @return configuration list
     */
    List<DataSourceConfigDO> getDataSourceConfigList();

}
