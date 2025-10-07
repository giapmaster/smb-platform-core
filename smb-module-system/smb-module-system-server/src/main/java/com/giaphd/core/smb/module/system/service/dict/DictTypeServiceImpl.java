package com.giaphd.core.smb.module.system.service.dict;

import static com.giaphd.core.smb.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.DICT_TYPE_HAS_CHILDREN;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.DICT_TYPE_NAME_DUPLICATE;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.DICT_TYPE_NOT_EXISTS;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.DICT_TYPE_TYPE_DUPLICATE;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.framework.common.util.date.LocalDateTimeUtils;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.module.system.controller.admin.dict.vo.type.DictTypePageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.dict.vo.type.DictTypeSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.dict.DictTypeDO;
import com.giaphd.core.smb.module.system.dal.mysql.dict.DictTypeMapper;
import com.google.common.annotations.VisibleForTesting;

import cn.hutool.core.util.StrUtil;
import jakarta.annotation.Resource;

/**
 * Dictionary Type Service Implementation Class
 *
 * @author Taro path source code
 */
@Service
public class DictTypeServiceImpl implements DictTypeService {

    @Resource
    private DictDataService dictDataService;

    @Resource
    private DictTypeMapper dictTypeMapper;

    @Override
    public PageResult<DictTypeDO> getDictTypePage(DictTypePageReqVO pageReqVO) {
        return dictTypeMapper.selectPage(pageReqVO);
    }

    @Override
    public DictTypeDO getDictType(Long id) {
        return dictTypeMapper.selectById(id);
    }

    @Override
    public DictTypeDO getDictType(String type) {
        return dictTypeMapper.selectByType(type);
    }

    @Override
    public Long createDictType(DictTypeSaveReqVO createReqVO) {
        // checkDictionary Typeofnameofonlysex
        validateDictTypeNameUnique(null, createReqVO.getName());
        // checkDictionary Typeoftypeofonlysex
        validateDictTypeUnique(null, createReqVO.getType());

        // insertDictionary Type
        DictTypeDO dictType = BeanUtils.toBean(createReqVO, DictTypeDO.class);
        dictType.setDeletedTime(LocalDateTimeUtils.EMPTY); // Unique index, avoid null value
        dictTypeMapper.insert(dictType);
        return dictType.getId();
    }

    @Override
    public void updateDictType(DictTypeSaveReqVO updateReqVO) {
        // Verify your existence
        validateDictTypeExists(updateReqVO.getId());
        // checkDictionary Typeofnameofonlysex
        validateDictTypeNameUnique(updateReqVO.getId(), updateReqVO.getName());
        // checkDictionary Typeoftypeofonlysex
        validateDictTypeUnique(updateReqVO.getId(), updateReqVO.getType());

        // renewDictionary Type
        DictTypeDO updateObj = BeanUtils.toBean(updateReqVO, DictTypeDO.class);
        dictTypeMapper.updateById(updateObj);
    }

    @Override
    public void deleteDictType(Long id) {
        // Verify whether it exists
        DictTypeDO dictType = validateDictTypeExists(id);
        // Verify whether there is dictionary data
        if (dictDataService.getDictDataCountByDictType(dictType.getType()) > 0) {
            throw exception(DICT_TYPE_HAS_CHILDREN);
        }
        // deleteDictionary Type
        dictTypeMapper.updateToDelete(id, LocalDateTime.now());
    }

    @Override
    public void deleteDictTypeList(List<Long> ids) {
        // 1. Verify whether there is dictionary data
        List<DictTypeDO> dictTypes = dictTypeMapper.selectByIds(ids);
        dictTypes.forEach(dictType -> {
            if (dictDataService.getDictDataCountByDictType(dictType.getType()) > 0) {
                throw exception(DICT_TYPE_HAS_CHILDREN);
            }
        });

        // 2. Batch DeleteDictionary Type
        LocalDateTime now = LocalDateTime.now();
        ids.forEach(id -> dictTypeMapper.updateToDelete(id, now));
    }

    @Override
    public List<DictTypeDO> getDictTypeList() {
        return dictTypeMapper.selectList();
    }

    @VisibleForTesting
    void validateDictTypeNameUnique(Long id, String name) {
        DictTypeDO dictType = dictTypeMapper.selectByName(name);
        if (dictType == null) {
            return;
        }
        // if id It is empty, which means you don't need to compare whether it is the same id ofDictionary Type
        if (id == null) {
            throw exception(DICT_TYPE_NAME_DUPLICATE);
        }
        if (!dictType.getId().equals(id)) {
            throw exception(DICT_TYPE_NAME_DUPLICATE);
        }
    }

    @VisibleForTesting
    void validateDictTypeUnique(Long id, String type) {
        if (StrUtil.isEmpty(type)) {
            return;
        }
        DictTypeDO dictType = dictTypeMapper.selectByType(type);
        if (dictType == null) {
            return;
        }
        // if id It is empty, which means you don't need to compare whether it is the same id ofDictionary Type
        if (id == null) {
            throw exception(DICT_TYPE_TYPE_DUPLICATE);
        }
        if (!dictType.getId().equals(id)) {
            throw exception(DICT_TYPE_TYPE_DUPLICATE);
        }
    }

    @VisibleForTesting
    DictTypeDO validateDictTypeExists(Long id) {
        if (id == null) {
            return null;
        }
        DictTypeDO dictType = dictTypeMapper.selectById(id);
        if (dictType == null) {
            throw exception(DICT_TYPE_NOT_EXISTS);
        }
        return dictType;
    }

}
