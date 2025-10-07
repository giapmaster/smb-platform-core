package com.giaphd.core.smb.module.infra.service.codegen;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.CodegenCreateListReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.CodegenUpdateReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.table.CodegenTablePageReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.codegen.vo.table.DatabaseTableRespVO;
import com.giaphd.core.smb.module.infra.dal.dataobject.codegen.CodegenColumnDO;
import com.giaphd.core.smb.module.infra.dal.dataobject.codegen.CodegenTableDO;

import java.util.List;
import java.util.Map;

/**
 * Code generation Service interface
 *
 * @author Taro path source code
 */
public interface CodegenService {

    /**
     * åŸºäºŽæ•°æ®åº“çš„è¡¨ç»“æž„ï¼Œåˆ›å»ºCode generationå™¨çš„Table definition
     *
     * @param author author
     * @param reqVO  Table information
     * @return Created table definition numbered array
     */
    List<Long> createCodegenList(String author, CodegenCreateListReqVO reqVO);

    /**
     * Update the table and field definitions of the database
     *
     * @param updateReqVO Update information
     */
    void updateCodegen(CodegenUpdateReqVO updateReqVO);

    /**
     * Based on the database table structure, synchronize the table and field definitions of the database
     *
     * @param tableId Table number
     */
    void syncCodegenFromDB(Long tableId);

    /**
     * Delete the table and field definitions of the database
     *
     * @param tableId Data number
     */
    void deleteCodegen(Long tableId);

    /**
     * æ‰¹é‡Delete the table and field definitions of the database
     *
     * @param tableIds Data numberåˆ—è¡¨
     */
    void deleteCodegenList(List<Long> tableIds);

    /**
     * Get a list of table definitions
     *
     * @param dataSourceConfigId Data source configuration number
     * @return Table definition list
     */
    List<CodegenTableDO> getCodegenTableList(Long dataSourceConfigId);

    /**
     * Obtain table definition pagination
     *
     * @param pageReqVO Pagination conditions
     * @return Table definition pagination
     */
    PageResult<CodegenTableDO> getCodegenTablePage(CodegenTablePageReqVO pageReqVO);

    /**
     * Obtain table definition
     *
     * @param id Table number
     * @return Table definition
     */
    CodegenTableDO getCodegenTable(Long id);

    /**
     * Get an array of field definitions for the specified table
     *
     * @param tableId Table number
     * @return Field definition array
     */
    List<CodegenColumnDO> getCodegenColumnListByTableId(Long tableId);

    /**
     * æ‰§è¡ŒæŒ‡å®šè¡¨çš„Code generation
     *
     * @param tableId Table number
     * @return Generate resultsã€‚key as file path,value For the corresponding code content
     */
    Map<String, String> generationCodes(Long tableId);

    /**
     * èŽ·å¾—æ•°æ®åº“è‡ªå¸¦çš„Table definition list
     *
     * @param dataSourceConfigId Data source configuration number
     * @param name               Table name
     * @param comment            Table description
     * @return Table definition list
     */
    List<DatabaseTableRespVO> getDatabaseTableList(Long dataSourceConfigId, String name, String comment);

}

