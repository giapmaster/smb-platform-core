package com.giaphd.core.smb.module.infra.service.demo.demo03.inner;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo03.inner.vo.Demo03StudentInnerPageReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo03.inner.vo.Demo03StudentInnerSaveReqVO;
import com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo03.Demo03CourseDO;
import com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo03.Demo03GradeDO;
import com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo03.Demo03StudentDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * student Service interface
 *
 * @author Taro path source code
 */
public interface Demo03StudentInnerService {

    /**
     * åˆ›å»ºstudent
     *
     * @param createReqVO Create information
     * @return serial number
     */
    Long createDemo03Student(@Valid Demo03StudentInnerSaveReqVO createReqVO);

    /**
     * æ›´æ–°student
     *
     * @param updateReqVO Update information
     */
    void updateDemo03Student(@Valid Demo03StudentInnerSaveReqVO updateReqVO);

    /**
     * åˆ é™¤student
     *
     * @param id serial number
     */
    void deleteDemo03Student(Long id);

    /**
     * æ‰¹é‡åˆ é™¤student
     *
     * @param ids serial number
     */
    void deleteDemo03StudentList(List<Long> ids);

    /**
     * èŽ·å¾—student
     *
     * @param id serial number
     * @return student
     */
    Demo03StudentDO getDemo03Student(Long id);

    /**
     * èŽ·å¾—studentåˆ†é¡µ
     *
     * @param pageReqVO Pagination query
     * @return studentåˆ†é¡µ
     */
    PageResult<Demo03StudentDO> getDemo03StudentPage(Demo03StudentInnerPageReqVO pageReqVO);

    // ==================== å­è¡¨ï¼ˆstudentè¯¾ç¨‹ï¼‰ ====================

    /**
     * èŽ·å¾—studentè¯¾ç¨‹åˆ—è¡¨
     *
     * @param studentId studentserial number
     * @return studentè¯¾ç¨‹åˆ—è¡¨
     */
    List<Demo03CourseDO> getDemo03CourseListByStudentId(Long studentId);

    // ==================== å­è¡¨ï¼ˆstudentç­çº§ï¼‰ ====================

    /**
     * èŽ·å¾—studentç­çº§
     *
     * @param studentId studentserial number
     * @return studentç­çº§
     */
    Demo03GradeDO getDemo03GradeByStudentId(Long studentId);

}
