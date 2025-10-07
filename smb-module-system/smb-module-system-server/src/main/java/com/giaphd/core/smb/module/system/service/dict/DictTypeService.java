package com.giaphd.core.smb.module.system.service.dict;

import java.util.List;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.controller.admin.dict.vo.type.DictTypePageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.dict.vo.type.DictTypeSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.dict.DictTypeDO;

/**
 * Dictionary Type Service interface
 *
 * @author Taro path source code
 */
public interface DictTypeService {

    /**
     * createDictionary Type
     *
     * @param createReqVO Dictionary Typeinformation
     * @return Dictionary Typeserial number
     */
    Long createDictType(DictTypeSaveReqVO createReqVO);

    /**
     * renewDictionary Type
     *
     * @param updateReqVO Dictionary Typeinformation
     */
    void updateDictType(DictTypeSaveReqVO updateReqVO);

    /**
     * deleteDictionary Type
     *
     * @param id Dictionary Typeserial number
     */
    void deleteDictType(Long id);

    /**
     * Batch DeleteDictionary Type
     *
     * @param ids Dictionary TypeNumber list
     */
    void deleteDictTypeList(List<Long> ids);

    /**
     * getDictionary TypePagination list
     *
     * @param pageReqVO Pagination request
     * @return Dictionary TypePagination list
     */
    PageResult<DictTypeDO> getDictTypePage(DictTypePageReqVO pageReqVO);

    /**
     * getDictionary TypedetailedAffection
     *
     * @param id Dictionary Typeserial number
     * @return Dictionary Type
     */
    DictTypeDO getDictType(Long id);

    /**
     * getDictionary TypedetailedAffection
     *
     * @param type Dictionary Type
     * @return Dictionary TypedetailedAffection
     */
    DictTypeDO getDictType(String type);

    /**
     * Get allDictionary TypeList
     *
     * @return Dictionary TypeList
     */
    List<DictTypeDO> getDictTypeList();

}
