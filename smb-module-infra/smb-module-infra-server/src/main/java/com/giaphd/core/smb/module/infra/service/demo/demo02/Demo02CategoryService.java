package com.giaphd.core.smb.module.infra.service.demo.demo02;

import java.util.List;

import com.giaphd.core.smb.module.infra.controller.admin.demo.demo02.vo.Demo02CategoryListReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo02.vo.Demo02CategorySaveReqVO;
import com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo02.Demo02CategoryDO;

import jakarta.validation.Valid;

/**
 * Category sample service contract.
 *
 * @author Taro path source code
 */
public interface Demo02CategoryService {

    /**
     * Create a category.
     *
     * @param createReqVO payload
     * @return identifier
     */
    Long createCategory(@Valid Demo02CategorySaveReqVO createReqVO);

    /**
     * Update a category.
     *
     * @param updateReqVO payload
     */
    void updateCategory(@Valid Demo02CategorySaveReqVO updateReqVO);

    /**
     * Delete a category.
     *
     * @param id identifier
     */
    void deleteCategory(Long id);

    /**
     * Fetch a single category.
     *
     * @param id identifier
     * @return category data
     */
    Demo02CategoryDO getCategory(Long id);

    /**
     * List all categories.
     *
     * @return category list
     */
    List<Demo02CategoryDO> getCategoryList(Demo02CategoryListReqVO listReqVO);

}
