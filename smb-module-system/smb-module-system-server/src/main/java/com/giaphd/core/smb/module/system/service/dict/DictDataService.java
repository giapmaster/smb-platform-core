package com.giaphd.core.smb.module.system.service.dict;

import java.util.Collection;
import java.util.List;

import org.springframework.lang.Nullable;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.controller.admin.dict.vo.data.DictDataPageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.dict.vo.data.DictDataSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.dict.DictDataDO;

/**
 * Dictionary data Service interface
 *
 * @author ruoyi
 */
public interface DictDataService {

    /**
     * createDictionary data
     *
     * @param createReqVO Dictionary datainformation
     * @return Dictionary dataserial number
     */
    Long createDictData(DictDataSaveReqVO createReqVO);

    /**
     * renewDictionary data
     *
     * @param updateReqVO Dictionary datainformation
     */
    void updateDictData(DictDataSaveReqVO updateReqVO);

    /**
     * deleteDictionary data
     *
     * @param id Dictionary dataserial number
     */
    void deleteDictData(Long id);

    /**
     * Batch DeleteDictionary data
     *
     * @param ids Dictionary dataNumber list
     */
    void deleteDictDataList(List<Long> ids);

    /**
     * getDictionary dataList
     *
     * @param status   state
     * @param dictType Dictionary Type
     * @return Dictionary dataCompleteList
     */
    List<DictDataDO> getDictDataList(@Nullable Integer status, @Nullable String dictType);

    /**
     * getDictionary dataPagination list
     *
     * @param pageReqVO Pagination request
     * @return Dictionary dataPagination list
     */
    PageResult<DictDataDO> getDictDataPage(DictDataPageReqVO pageReqVO);

    /**
     * getDictionary datadetailedAffection
     *
     * @param id Dictionary dataserial number
     * @return Dictionary data
     */
    DictDataDO getDictData(Long id);

    /**
     * getSpecifyDictionary TypeofNumber of data
     *
     * @param dictType Dictionary Type
     * @return Number of data
     */
    long getDictDataCountByDictType(String dictType);

    /**
     * checkDictionary dataWewhetherhaveeffect。The following situations are deemed invalid:
     * 1. Dictionary dataDoes not exist
     * 2. Dictionary dataquiltbanuse
     *
     * @param dictType Dictionary Type
     * @param values   Dictionary datavalueofArray
     */
    void validateDictDataList(String dictType, Collection<String> values);

    /**
     * getSpecifyofDictionary data
     *
     * @param dictType Dictionary Type
     * @param value    Dictionary datavalue
     * @return Dictionary data
     */
    DictDataDO getDictData(String dictType, String value);

    /**
     * untieAnalysisgetSpecifyofDictionary data，From cache
     *
     * @param dictType Dictionary Type
     * @param label    Dictionary dataStandardsign
     * @return Dictionary data
     */
    DictDataDO parseDictData(String dictType, String label);

    /**
     * getSpecifyData TypeofDictionary dataList
     *
     * @param dictType Dictionary Type
     * @return Dictionary dataList
     */
    List<DictDataDO> getDictDataListByDictType(String dictType);

}
