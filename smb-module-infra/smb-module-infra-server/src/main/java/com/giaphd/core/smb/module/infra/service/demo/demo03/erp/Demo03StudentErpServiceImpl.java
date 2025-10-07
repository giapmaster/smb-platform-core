package com.giaphd.core.smb.module.infra.service.demo.demo03.erp;

import cn.hutool.core.collection.CollUtil;
import com.giaphd.core.smb.framework.common.pojo.PageParam;
import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo03.erp.vo.Demo03StudentErpPageReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo03.erp.vo.Demo03StudentErpSaveReqVO;
import com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo03.Demo03CourseDO;
import com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo03.Demo03GradeDO;
import com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo03.Demo03StudentDO;
import com.giaphd.core.smb.module.infra.dal.mysql.demo.demo03.erp.Demo03CourseErpMapper;
import com.giaphd.core.smb.module.infra.dal.mysql.demo.demo03.erp.Demo03GradeErpMapper;
import com.giaphd.core.smb.module.infra.dal.mysql.demo.demo03.erp.Demo03StudentErpMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.giaphd.core.smb.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.giaphd.core.smb.module.infra.enums.ErrorCodeConstants.*;

/**
 * student Service Implementation Class
 *
 * @author Taro path source code
 */
@Service
@Validated
public class Demo03StudentErpServiceImpl implements Demo03StudentErpService {

    @Resource
    private Demo03StudentErpMapper demo03StudentErpMapper;
    @Resource
    private Demo03CourseErpMapper demo03CourseErpMapper;
    @Resource
    private Demo03GradeErpMapper demo03GradeErpMapper;

    @Override
    public Long createDemo03Student(Demo03StudentErpSaveReqVO createReqVO) {
        // insert
        Demo03StudentDO demo03Student = BeanUtils.toBean(createReqVO, Demo03StudentDO.class);
        demo03StudentErpMapper.insert(demo03Student);
        // return
        return demo03Student.getId();
    }

    @Override
    public void updateDemo03Student(Demo03StudentErpSaveReqVO updateReqVO) {
        // Verify existence
        validateDemo03StudentExists(updateReqVO.getId());
        // renew
        Demo03StudentDO updateObj = BeanUtils.toBean(updateReqVO, Demo03StudentDO.class);
        demo03StudentErpMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteDemo03Student(Long id) {
        // Verify existence
        validateDemo03StudentExists(id);
        // delete
        demo03StudentErpMapper.deleteById(id);

        // deleteå­è¡¨
        deleteDemo03CourseByStudentId(id);
        deleteDemo03GradeByStudentId(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteDemo03StudentList(List<Long> ids) {
        // Verify existence
        validateDemo03StudentExists(ids);
        // delete
        demo03StudentErpMapper.deleteByIds(ids);

        // deleteå­è¡¨
        deleteDemo03CourseByStudentIds(ids);
        deleteDemo03GradeByStudentIds(ids);
    }

    private void validateDemo03StudentExists(List<Long> ids) {
        List<Demo03StudentDO> list = demo03StudentErpMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(DEMO03_STUDENT_NOT_EXISTS);
        }
    }

    private void validateDemo03StudentExists(Long id) {
        if (demo03StudentErpMapper.selectById(id) == null) {
            throw exception(DEMO03_STUDENT_NOT_EXISTS);
        }
    }

    @Override
    public Demo03StudentDO getDemo03Student(Long id) {
        return demo03StudentErpMapper.selectById(id);
    }

    @Override
    public PageResult<Demo03StudentDO> getDemo03StudentPage(Demo03StudentErpPageReqVO pageReqVO) {
        return demo03StudentErpMapper.selectPage(pageReqVO);
    }

    // ==================== å­è¡¨ï¼ˆstudentè¯¾ç¨‹ï¼‰ ====================

    @Override
    public PageResult<Demo03CourseDO> getDemo03CoursePage(PageParam pageReqVO, Long studentId) {
        return demo03CourseErpMapper.selectPage(pageReqVO, studentId);
    }

    @Override
    public Long createDemo03Course(Demo03CourseDO demo03Course) {
        demo03CourseErpMapper.insert(demo03Course);
        return demo03Course.getId();
    }

    @Override
    public void updateDemo03Course(Demo03CourseDO demo03Course) {
        // Verify existence
        validateDemo03CourseExists(demo03Course.getId());
        // renew
        demo03Course.clean();
        demo03CourseErpMapper.updateById(demo03Course);
    }

    @Override
    public void deleteDemo03Course(Long id) {
        // delete
        demo03CourseErpMapper.deleteById(id);
    }

    @Override
    public void deleteDemo03CourseList(List<Long> ids) {
        // delete
        demo03CourseErpMapper.deleteByIds(ids);
    }

    @Override
    public Demo03CourseDO getDemo03Course(Long id) {
        return demo03CourseErpMapper.selectById(id);
    }

    private void validateDemo03CourseExists(Long id) {
        if (demo03CourseErpMapper.selectById(id) == null) {
            throw exception(DEMO03_COURSE_NOT_EXISTS);
        }
    }

    private void deleteDemo03CourseByStudentId(Long studentId) {
        demo03CourseErpMapper.deleteByStudentId(studentId);
    }

    private void deleteDemo03CourseByStudentIds(List<Long> studentIds) {
        demo03CourseErpMapper.deleteByStudentIds(studentIds);
    }

    // ==================== å­è¡¨ï¼ˆstudentç­çº§ï¼‰ ====================

    @Override
    public PageResult<Demo03GradeDO> getDemo03GradePage(PageParam pageReqVO, Long studentId) {
        return demo03GradeErpMapper.selectPage(pageReqVO, studentId);
    }

    @Override
    public Long createDemo03Grade(Demo03GradeDO demo03Grade) {
        // Verify that it already exists
        if (demo03GradeErpMapper.selectByStudentId(demo03Grade.getStudentId()) != null) {
            throw exception(DEMO03_GRADE_EXISTS);
        }
        // insert
        demo03GradeErpMapper.insert(demo03Grade);
        return demo03Grade.getId();
    }

    @Override
    public void updateDemo03Grade(Demo03GradeDO demo03Grade) {
        // Verify existence
        validateDemo03GradeExists(demo03Grade.getId());
        // renew
        demo03Grade.clean();
        demo03GradeErpMapper.updateById(demo03Grade);
    }

    @Override
    public void deleteDemo03Grade(Long id) {
        // delete
        demo03GradeErpMapper.deleteById(id);
    }

    @Override
    public void deleteDemo03GradeList(List<Long> ids) {
        // delete
        demo03GradeErpMapper.deleteByIds(ids);
    }

    @Override
    public Demo03GradeDO getDemo03Grade(Long id) {
        return demo03GradeErpMapper.selectById(id);
    }

    private void validateDemo03GradeExists(Long id) {
        if (demo03GradeErpMapper.selectById(id) == null) {
            throw exception(DEMO03_GRADE_NOT_EXISTS);
        }
    }

    private void deleteDemo03GradeByStudentId(Long studentId) {
        demo03GradeErpMapper.deleteByStudentId(studentId);
    }

    private void deleteDemo03GradeByStudentIds(List<Long> studentIds) {
        demo03GradeErpMapper.deleteByStudentIds(studentIds);
    }

}
