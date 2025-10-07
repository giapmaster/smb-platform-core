package com.giaphd.core.smb.module.infra.service.demo.demo01;

import cn.hutool.core.collection.CollUtil;
import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo01.vo.Demo01ContactPageReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo01.vo.Demo01ContactSaveReqVO;
import com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo01.Demo01ContactDO;
import com.giaphd.core.smb.module.infra.dal.mysql.demo.demo01.Demo01ContactMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.giaphd.core.smb.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.giaphd.core.smb.module.infra.enums.ErrorCodeConstants.DEMO01_CONTACT_NOT_EXISTS;

/**
 * Sample Contact Service Implementation Class
 *
 * @author Taro path source code
 */
@Service
@Validated
public class Demo01ContactServiceImpl implements Demo01ContactService {

    @Resource
    private Demo01ContactMapper demo01ContactMapper;

    @Override
    public Long createContact(Demo01ContactSaveReqVO createReqVO) {
        // insert
        Demo01ContactDO demo01Contact = BeanUtils.toBean(createReqVO, Demo01ContactDO.class);
        demo01ContactMapper.insert(demo01Contact);
        // return
        return demo01Contact.getId();
    }

    @Override
    public void updateContact(Demo01ContactSaveReqVO updateReqVO) {
        // Verify existence
        validateDemo01ContactExists(updateReqVO.getId());
        // renew
        Demo01ContactDO updateObj = BeanUtils.toBean(updateReqVO, Demo01ContactDO.class);
        demo01ContactMapper.updateById(updateObj);
    }

    @Override
    public void deleteContact(Long id) {
        // Verify existence
        validateDemo01ContactExists(id);
        // delete
        demo01ContactMapper.deleteById(id);
    }

    @Override
    public void deleteContactList(List<Long> ids) {
        // Verify existence
        validateDemo01ContactExists(ids);
        // delete
        demo01ContactMapper.deleteByIds(ids);
    }

    private void validateDemo01ContactExists(List<Long> ids) {
        List<Demo01ContactDO> list = demo01ContactMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(DEMO01_CONTACT_NOT_EXISTS);
        }
    }

    private void validateDemo01ContactExists(Long id) {
        if (demo01ContactMapper.selectById(id) == null) {
            throw exception(DEMO01_CONTACT_NOT_EXISTS);
        }
    }

    @Override
    public Demo01ContactDO getContact(Long id) {
        return demo01ContactMapper.selectById(id);
    }

    @Override
    public PageResult<Demo01ContactDO> getContactPage(Demo01ContactPageReqVO pageReqVO) {
        return demo01ContactMapper.selectPage(pageReqVO);
    }

}