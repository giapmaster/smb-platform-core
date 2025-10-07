package com.giaphd.core.smb.module.infra.service.demo.demo03.normal;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo03.normal.vo.Demo03StudentNormalPageReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo03.normal.vo.Demo03StudentNormalSaveReqVO;
import com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo03.Demo03CourseDO;
import com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo03.Demo03GradeDO;
import com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo03.Demo03StudentDO;

import java.util.List;

/**
 * Student service contract.
 *
 * @author Taro path source code
 */
public interface Demo03StudentNormalService {

    /**
     * Create a student.
     *
     * @param createReqVO payload
     * @return identifier
     */
    Long createDemo03Student(Demo03StudentNormalSaveReqVO createReqVO);

    /**
     * Update a student.
     *
     * @param updateReqVO payload
     */
    void updateDemo03Student(Demo03StudentNormalSaveReqVO updateReqVO);

    /**
     * Delete a student.
     *
     * @param id identifier
     */
    void deleteDemo03Student(Long id);

    /**
     * Delete students in bulk.
     *
     * @param ids identifiers
     */
    void deleteDemo03StudentList(List<Long> ids);

    /**
     * Retrieve a student.
     *
     * @param id identifier
     * @return student information
     */
    Demo03StudentDO getDemo03Student(Long id);

    /**
     * Retrieve students with pagination.
     *
     * @param pageReqVO pagination query
     * @return paginated result
     */
    PageResult<Demo03StudentDO> getDemo03StudentPage(Demo03StudentNormalPageReqVO pageReqVO);

    // ==================== Child table (student - course) ====================

    /**
     * List the courses for the specified student.
     *
     * @param studentId identifier
     * @return course list
     */
    List<Demo03CourseDO> getDemo03CourseListByStudentId(Long studentId);

    // ==================== Child table (student - class) ====================

    /**
     * Retrieve the class information for the specified student.
     *
     * @param studentId identifier
     * @return class details
     */
    Demo03GradeDO getDemo03GradeByStudentId(Long studentId);

}

