package com.giaphd.core.smb.module.infra.service.db;

import com.baomidou.mybatisplus.generator.config.po.TableInfo;

import java.util.List;

/**
 * Database table Service
 *
 * @author Taro path source code
 */
public interface DatabaseTableService {

    /**
     * Obtain a list of tables based on table names + Table description for fuzzy matching
     *
     * @param dataSourceConfigId Data source configuration number
     * @param nameLike           Table name, fuzzy match
     * @param commentLike        Table description, fuzzy matching
     * @return Table list
     */
    List<TableInfo> getTableList(Long dataSourceConfigId, String nameLike, String commentLike);

    /**
     * Obtain the specified table name
     *
     * @param dataSourceConfigId Data source configuration number
     * @param tableName          Table name
     * @return surface
     */
    TableInfo getTable(Long dataSourceConfigId, String tableName);

}
