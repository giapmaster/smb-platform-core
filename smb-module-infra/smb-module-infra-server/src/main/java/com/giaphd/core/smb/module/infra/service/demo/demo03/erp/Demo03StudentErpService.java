package com.giaphd.core.smb.module.infra.service.demo.demo03.erp;

import com.giaphd.core.smb.framework.common.pojo.PageParam;
import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo03.erp.vo.Demo03StudentErpPageReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo03.erp.vo.Demo03StudentErpSaveReqVO;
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
public interface Demo03StudentErpService {

    /**
     * åˆ›å»ºstudent
     *
     * @param createReqVO Create information
     * @return serial number
     */
    Long createDemo03Student(@Valid Demo03StudentErpSaveReqVO createReqVO);

    /**
     * æ›´æ–°student
     *
     * @param updateReqVO Update information
     */
    void updateDemo03Student(@Valid Demo03StudentErpSaveReqVO updateReqVO);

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
    PageResult<Demo03StudentDO> getDemo03StudentPage(Demo03StudentErpPageReqVO pageReqVO);

    // ==================== å­è¡¨ï¼ˆstudentè¯¾ç¨‹ï¼‰ ====================

    /**
     * èŽ·å¾—studentè¯¾ç¨‹åˆ†é¡µ
     *
     * @param pageReqVO Pagination query
     * @param studentId studentserial number
     * @return studentè¯¾ç¨‹åˆ†é¡µ
     */
    PageResult<Demo03CourseDO> getDemo03CoursePage(PageParam pageReqVO, Long studentId);

    /**
     * åˆ›å»ºstudentè¯¾ç¨‹
     *
     * @param demo03Course Create information
     * @return serial number
     */
    Long createDemo03Course(@Valid Demo03CourseDO demo03Course);

    /**
     * æ›´æ–°studentè¯¾ç¨‹
     *
     * @param demo03Course Update information
     */
    void updateDemo03Course(@Valid Demo03CourseDO demo03Course);

    /**
     * åˆ é™¤studentè¯¾ç¨‹
     *
     * @param id serial number
     */
    void deleteDemo03Course(Long id);

    /**
     * æ‰¹é‡åˆ é™¤studentè¯¾ç¨‹
     *
     * @param ids serial number
     */
    void deleteDemo03CourseList(List<Long> ids);

    /**
     * èŽ·å¾—studentè¯¾ç¨‹
     *
     * @param id serial number
     * @return studentè¯¾ç¨‹
     */
    Demo03CourseDO getDemo03Course(Long id);

    // ==================== å­è¡¨ï¼ˆstudentç­çº§ï¼‰ ====================

    /**
     * èŽ·å¾—studentç­çº§åˆ†é¡µ
     *
     * @param pageReqVO Pagination query
     * @param studentId studentserial number
     * @return studentç­çº§åˆ†é¡µ
     */
    PageResult<Demo03GradeDO> getDemo03GradePage(PageParam pageReqVO, Long studentId);

    /**
     * åˆ›å»ºstudentç­çº§
     *
     * @param demo03Grade Create information
     * @return serial number
     */
    Long createDemo03Grade(@Valid Demo03GradeDO demo03Grade);

    /**
     * æ›´æ–°studentç­çº§
     *
     * @param demo03Grade Update information
     */
    void updateDemo03Grade(@Valid Demo03GradeDO demo03Grade);

    /**
     * åˆ é™¤studentç­çº§
     *
     * @param id serial number
     */
    void deleteDemo03Grade(Long id);

    /**
     * æ‰¹é‡åˆ é™¤studentç­çº§
     *
     * @param ids serial number
     */
    void deleteDemo03GradeList(List<Long> ids);

    /**
     * èŽ·å¾—studentç­çº§
     *
     * @param id serial number
     * @return studentç­çº§
     */
    Demo03GradeDO getDemo03Grade(Long id);

}
