package com.giaphd.core.smb.module.infra.service.demo.demo02;

import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo02.vo.Demo02CategoryListReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo02.vo.Demo02CategorySaveReqVO;
import com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo02.Demo02CategoryDO;
import com.giaphd.core.smb.module.infra.dal.mysql.demo.demo02.Demo02CategoryMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Objects;

import static com.giaphd.core.smb.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.giaphd.core.smb.module.infra.enums.ErrorCodeConstants.*;

/**
 * Example classification Service Implementation Class
 *
 * @author Taro path source code
 */
@Service
@Validated
public class Demo02CategoryServiceImpl implements Demo02CategoryService {

    @Resource
    private Demo02CategoryMapper demo02CategoryMapper;

    @Override
    public Long createCategory(Demo02CategorySaveReqVO createReqVO) {
        // Verify the validity of parent number
        validateParentDemo02Category(null, createReqVO.getParentId());
        // Verify the uniqueness of the name
        validateCategoryNameUnique(null, createReqVO.getParentId(), createReqVO.getName());

        // insert
        Demo02CategoryDO demo02Category = BeanUtils.toBean(createReqVO, Demo02CategoryDO.class);
        demo02CategoryMapper.insert(demo02Category);
        // return
        return demo02Category.getId();
    }

    @Override
    public void updateCategory(Demo02CategorySaveReqVO updateReqVO) {
        // Verify existence
        validateDemo02CategoryExists(updateReqVO.getId());
        // Verify the validity of parent number
        validateParentDemo02Category(updateReqVO.getId(), updateReqVO.getParentId());
        // Verify the uniqueness of the name
        validateCategoryNameUnique(updateReqVO.getId(), updateReqVO.getParentId(), updateReqVO.getName());

        // renew
        Demo02CategoryDO updateObj = BeanUtils.toBean(updateReqVO, Demo02CategoryDO.class);
        demo02CategoryMapper.updateById(updateObj);
    }

    @Override
    public void deleteCategory(Long id) {
        // Verify existence
        validateDemo02CategoryExists(id);
        // æ ¡éªŒæ˜¯å¦æœ‰å­Example classification
        if (demo02CategoryMapper.selectCountByParentId(id) > 0) {
            throw exception(DEMO02_CATEGORY_EXITS_CHILDREN);
        }
        // delete
        demo02CategoryMapper.deleteById(id);
    }

    private void validateDemo02CategoryExists(Long id) {
        if (demo02CategoryMapper.selectById(id) == null) {
            throw exception(DEMO02_CATEGORY_NOT_EXISTS);
        }
    }

    private void validateParentDemo02Category(Long id, Long parentId) {
        if (parentId == null || Demo02CategoryDO.PARENT_ID_ROOT.equals(parentId)) {
            return;
        }
        // 1. ä¸èƒ½è®¾ç½®è‡ªå·±ä¸ºçˆ¶Example classification
        if (Objects.equals(id, parentId)) {
            throw exception(DEMO02_CATEGORY_PARENT_ERROR);
        }
        // 2. çˆ¶Example classificationä¸å­˜åœ¨
        Demo02CategoryDO parentDemo02Category = demo02CategoryMapper.selectById(parentId);
        if (parentDemo02Category == null) {
            throw exception(DEMO02_CATEGORY_PARENT_NOT_EXITS);
        }
        // 3. é€’å½’æ ¡éªŒçˆ¶Example classificationï¼Œifçˆ¶Example classificationæ˜¯è‡ªå·±çš„å­Example classificationï¼Œåˆ™æŠ¥é”™ï¼Œé¿å…å½¢æˆçŽ¯è·¯
        if (id == null) { // id It is empty, which means new, and there is no need to consider the loop
            return;
        }
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            // 3.1 Verification loop
            parentId = parentDemo02Category.getParentId();
            if (Objects.equals(id, parentId)) {
                throw exception(DEMO02_CATEGORY_PARENT_IS_CHILD);
            }
            // 3.2 ç»§ç»­é€’å½’ä¸‹ä¸€çº§çˆ¶Example classification
            if (parentId == null || Demo02CategoryDO.PARENT_ID_ROOT.equals(parentId)) {
                break;
            }
            parentDemo02Category = demo02CategoryMapper.selectById(parentId);
            if (parentDemo02Category == null) {
                break;
            }
        }
    }

    private void validateCategoryNameUnique(Long id, Long parentId, String name) {
        Demo02CategoryDO demo02Category = demo02CategoryMapper.selectByParentIdAndName(parentId, name);
        if (demo02Category == null) {
            return;
        }
        // if id It is empty, which means you don't need to compare whether it is the same id çš„Example classification
        if (id == null) {
            throw exception(DEMO02_CATEGORY_NAME_DUPLICATE);
        }
        if (!Objects.equals(demo02Category.getId(), id)) {
            throw exception(DEMO02_CATEGORY_NAME_DUPLICATE);
        }
    }

    @Override
    public Demo02CategoryDO getCategory(Long id) {
        return demo02CategoryMapper.selectById(id);
    }

    @Override
    public List<Demo02CategoryDO> getCategoryList(Demo02CategoryListReqVO listReqVO) {
        return demo02CategoryMapper.selectList(listReqVO);
    }

}
