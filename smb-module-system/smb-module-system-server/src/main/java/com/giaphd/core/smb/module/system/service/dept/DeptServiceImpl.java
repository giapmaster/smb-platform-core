package com.giaphd.core.smb.module.system.service.dept;

import static com.giaphd.core.smb.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.giaphd.core.smb.framework.common.util.collection.CollectionUtils.convertSet;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.DEPT_EXITS_CHILDREN;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.DEPT_NAME_DUPLICATE;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.DEPT_NOT_ENABLE;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.DEPT_NOT_FOUND;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.DEPT_PARENT_ERROR;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.DEPT_PARENT_IS_CHILD;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.DEPT_PARENT_NOT_EXITS;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.framework.datapermission.core.annotation.DataPermission;
import com.giaphd.core.smb.module.system.controller.admin.dept.vo.dept.DeptListReqVO;
import com.giaphd.core.smb.module.system.controller.admin.dept.vo.dept.DeptSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.dept.DeptDO;
import com.giaphd.core.smb.module.system.dal.mysql.dept.DeptMapper;
import com.giaphd.core.smb.module.system.dal.redis.RedisKeyConstants;
import com.google.common.annotations.VisibleForTesting;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;

/**
 * department Service Implementation Class
 *
 * @author Taro path source code
 */
@Service
@Validated
@Slf4j
public class DeptServiceImpl implements DeptService {

    @Resource
    private DeptMapper deptMapper;

    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.DEPT_CHILDREN_ID_LIST,
            allEntries = true) // allEntries Clear all caches，becauseoperateoneindivualdepartment，Multiple caches involved
    public Long createDept(DeptSaveReqVO createReqVO) {
        if (createReqVO.getParentId() == null) {
            createReqVO.setParentId(DeptDO.PARENT_ID_ROOT);
        }
        // checkfatherdepartmentofhaveeffectsex
        validateParentDept(null, createReqVO.getParentId());
        // checkdepartmentnameofonlysex
        validateDeptNameUnique(null, createReqVO.getParentId(), createReqVO.getName());

        // insertdepartment
        DeptDO dept = BeanUtils.toBean(createReqVO, DeptDO.class);
        deptMapper.insert(dept);
        return dept.getId();
    }

    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.DEPT_CHILDREN_ID_LIST,
            allEntries = true) // allEntries Clear all caches，becauseoperateoneindivualdepartment，Multiple caches involved
    public void updateDept(DeptSaveReqVO updateReqVO) {
        if (updateReqVO.getParentId() == null) {
            updateReqVO.setParentId(DeptDO.PARENT_ID_ROOT);
        }
        // Verify your existence
        validateDeptExists(updateReqVO.getId());
        // checkfatherdepartmentofhaveeffectsex
        validateParentDept(updateReqVO.getId(), updateReqVO.getParentId());
        // checkdepartmentnameofonlysex
        validateDeptNameUnique(updateReqVO.getId(), updateReqVO.getParentId(), updateReqVO.getName());

        // renewdepartment
        DeptDO updateObj = BeanUtils.toBean(updateReqVO, DeptDO.class);
        deptMapper.updateById(updateObj);
    }

    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.DEPT_CHILDREN_ID_LIST,
            allEntries = true) // allEntries Clear all caches，becauseoperateoneindivualdepartment，Multiple caches involved
    public void deleteDept(Long id) {
        // Verify whether it exists
        validateDeptExists(id);
        // checkwhetherhavesondepartment
        if (deptMapper.selectCountByParentId(id) > 0) {
            throw exception(DEPT_EXITS_CHILDREN);
        }
        // deletedepartment
        deptMapper.deleteById(id);
    }

    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.DEPT_CHILDREN_ID_LIST,
            allEntries = true) // allEntries Clear all caches，becauseoperateoneindivualdepartment，Multiple caches involved
    public void deleteDeptList(List<Long> ids) {
        // checkwhetherhavesondepartment
        for (Long id : ids) {
            if (deptMapper.selectCountByParentId(id) > 0) {
                throw exception(DEPT_EXITS_CHILDREN);
            }
        }

        // Batch Deletedepartment
        deptMapper.deleteByIds(ids);
    }

    @VisibleForTesting
    void validateDeptExists(Long id) {
        if (id == null) {
            return;
        }
        DeptDO dept = deptMapper.selectById(id);
        if (dept == null) {
            throw exception(DEPT_NOT_FOUND);
        }
    }

    @VisibleForTesting
    void validateParentDept(Long id, Long parentId) {
        if (parentId == null || DeptDO.PARENT_ID_ROOT.equals(parentId)) {
            return;
        }
        // 1. Noableset upSetOwnforfatherdepartment
        if (Objects.equals(id, parentId)) {
            throw exception(DEPT_PARENT_ERROR);
        }
        // 2. fatherdepartmentDoes not exist
        DeptDO parentDept = deptMapper.selectById(parentId);
        if (parentDept == null) {
            throw exception(DEPT_PARENT_NOT_EXITS);
        }
        // 3. DeliveryGo homecheckfatherdepartment，iffatherdepartmentyesOwnofsondepartment，An error is reported，avoidshapebecomeringroad
        if (id == null) { // id It is empty, which means new, and there is no need to consider the loop
            return;
        }
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            // 3.1 Verification loop
            parentId = parentDept.getParentId();
            if (Objects.equals(id, parentId)) {
                throw exception(DEPT_PARENT_IS_CHILD);
            }
            // 3.2 FollowContinuedDeliveryGo homeDownoneclassfatherdepartment
            if (parentId == null || DeptDO.PARENT_ID_ROOT.equals(parentId)) {
                break;
            }
            parentDept = deptMapper.selectById(parentId);
            if (parentDept == null) {
                break;
            }
        }
    }

    @VisibleForTesting
    void validateDeptNameUnique(Long id, Long parentId, String name) {
        DeptDO dept = deptMapper.selectByParentIdAndName(parentId, name);
        if (dept == null) {
            return;
        }
        // if id It is empty, which means you don't need to compare whether it is the same id ofdepartment
        if (id == null) {
            throw exception(DEPT_NAME_DUPLICATE);
        }
        if (ObjectUtil.notEqual(dept.getId(), id)) {
            throw exception(DEPT_NAME_DUPLICATE);
        }
    }

    @Override
    public DeptDO getDept(Long id) {
        return deptMapper.selectById(id);
    }

    @Override
    public List<DeptDO> getDeptList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return deptMapper.selectByIds(ids);
    }

    @Override
    public List<DeptDO> getDeptList(DeptListReqVO reqVO) {
        List<DeptDO> list = deptMapper.selectList(reqVO);
        list.sort(Comparator.comparing(DeptDO::getSort));
        return list;
    }

    @Override
    public List<DeptDO> getChildDeptList(Collection<Long> ids) {
        List<DeptDO> children = new LinkedList<>();
        // Traverse each layer
        Collection<Long> parentIds = ids;
        for (int i = 0; i < Short.MAX_VALUE; i++) { // use Short.MAX_VALUE avoid bug In the scene, there is a dead loop
            // Query the current layer，Placehaveofsondepartment
            List<DeptDO> depts = deptMapper.selectListByParentId(parentIds);
            // 1. ifwithouthavesondepartment，Then end the traversal
            if (CollUtil.isEmpty(depts)) {
                break;
            }
            // 2. ifhavesondepartment，Continue to traverse
            children.addAll(depts);
            parentIds = convertSet(depts, DeptDO::getId);
        }
        return children;
    }

    @Override
    public List<DeptDO> getDeptListByLeaderUserId(Long id) {
        return deptMapper.selectListByLeaderUserId(id);
    }

    @Override
    @DataPermission(enable = false) // Disable data permissions，avoidestablishstandIncorrectofcache
    @Cacheable(cacheNames = RedisKeyConstants.DEPT_CHILDREN_ID_LIST, key = "#id")
    public Set<Long> getChildDeptIdListFromCache(Long id) {
        List<DeptDO> children = getChildDeptList(id);
        return convertSet(children, DeptDO::getId);
    }

    @Override
    public void validateDeptList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        // Obtain department information
        Map<Long, DeptDO> deptMap = getDeptMap(ids);
        // check
        ids.forEach(id -> {
            DeptDO dept = deptMap.get(id);
            if (dept == null) {
                throw exception(DEPT_NOT_FOUND);
            }
            if (!CommonStatusEnum.ENABLE.getStatus().equals(dept.getStatus())) {
                throw exception(DEPT_NOT_ENABLE, dept.getName());
            }
        });
    }

}
