package com.giaphd.core.smb.module.infra.service.demo.demo01;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo01.vo.Demo01ContactPageReqVO;
import com.giaphd.core.smb.module.infra.controller.admin.demo.demo01.vo.Demo01ContactSaveReqVO;
import com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo01.Demo01ContactDO;

import java.util.List;

/**
 * Sample contact service contract.
 *
 * @author Taro path source code
 */
public interface Demo01ContactService {

    /**
     * Create a sample contact.
     *
     * @param createReqVO payload
     * @return identifier
     */
    Long createContact(Demo01ContactSaveReqVO createReqVO);

    /**
     * Update a sample contact.
     *
     * @param updateReqVO payload
     */
    void updateContact(Demo01ContactSaveReqVO updateReqVO);

    /**
     * Delete a sample contact.
     *
     * @param id identifier
     */
    void deleteContact(Long id);

    /**
     * Delete sample contacts in bulk.
     *
     * @param ids identifiers
     */
    void deleteContactList(List<Long> ids);

    /**
     * Retrieve a sample contact.
     *
     * @param id identifier
     * @return contact details
     */
    Demo01ContactDO getContact(Long id);

    /**
     * Retrieve contacts with pagination.
     *
     * @param pageReqVO pagination query
     * @return paginated contacts
     */
    PageResult<Demo01ContactDO> getContactPage(Demo01ContactPageReqVO pageReqVO);

}
