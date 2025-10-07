package com.giaphd.core.smb.module.system.service.dept;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.giaphd.core.smb.framework.common.util.collection.CollectionUtils;
import com.giaphd.core.smb.module.system.controller.admin.dept.vo.dept.DeptListReqVO;
import com.giaphd.core.smb.module.system.controller.admin.dept.vo.dept.DeptSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.dept.DeptDO;

/**
 * department Service interface
 *
 * @author Taro path source code
 */
public interface DeptService {

    /**
     * createdepartment
     *
     * @param createReqVO departmentinformation
     * @return departmentserial number
     */
    Long createDept(DeptSaveReqVO createReqVO);

    /**
     * renewdepartment
     *
     * @param updateReqVO departmentinformation
     */
    void updateDept(DeptSaveReqVO updateReqVO);

    /**
     * deletedepartment
     *
     * @param id departmentserial number
     */
    void deleteDept(Long id);

    /**
     * Batch Deletedepartment
     *
     * @param ids departmentNumbered array
     */
    void deleteDeptList(List<Long> ids);

    /**
     * getdepartmentinformation
     *
     * @param id departmentserial number
     * @return departmentinformation
     */
    DeptDO getDept(Long id);

    /**
     * getdepartmentinformationArray
     *
     * @param ids departmentNumbered array
     * @return departmentinformationArray
     */
    List<DeptDO> getDeptList(Collection<Long> ids);

    /**
     * screenselectdepartmentList
     *
     * @param reqVO Filter criteria request VO
     * @return departmentList
     */
    List<DeptDO> getDeptList(DeptListReqVO reqVO);

    /**
     * getSpecifyserial numberofdepartment Map
     *
     * @param ids departmentNumbered array
     * @return department Map
     */
    default Map<Long, DeptDO> getDeptMap(Collection<Long> ids) {
        List<DeptDO> list = getDeptList(ids);
        return CollectionUtils.convertMap(list, DeptDO::getId);
    }

    /**
     * getSpecifydepartmentofPlacehavesondepartment
     *
     * @param id departmentserial number
     * @return sondepartmentList
     */
    default List<DeptDO> getChildDeptList(Long id) {
        return getChildDeptList(Collections.singleton(id));
    }

    /**
     * getSpecifydepartmentofPlacehavesondepartment
     *
     * @param ids departmentNumbered array
     * @return sondepartmentList
     */
    List<DeptDO> getChildDeptList(Collection<Long> ids);

    /**
     * getSpecifycollarguideThoseofdepartmentList
     *
     * @param id Leader number
     * @return departmentList
     */
    List<DeptDO> getDeptListByLeaderUserId(Long id);

    /**
     * getPlacehavesondepartment，From cache
     *
     * @param id fatherdepartmentserial number
     * @return sondepartmentList
     */
    Set<Long> getChildDeptIdListFromCache(Long id);

    /**
     * checkdepartmentWewhetherhaveeffect。The following situations are deemed invalid:
     * 1. departmentserial numberDoes not exist
     * 2. departmentquiltbanuse
     *
     * @param ids Role number array
     */
    void validateDeptList(Collection<Long> ids);

}
