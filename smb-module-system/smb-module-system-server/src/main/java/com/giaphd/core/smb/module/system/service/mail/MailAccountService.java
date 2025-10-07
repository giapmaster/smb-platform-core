package com.giaphd.core.smb.module.system.service.mail;

import java.util.List;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.controller.admin.mail.vo.account.MailAccountPageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.mail.vo.account.MailAccountSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.mail.MailAccountDO;

import jakarta.validation.Valid;

/**
 * Email account Service interface
 *
 * @author wangjingyi
 * @since 2022-03-21
 */
public interface MailAccountService {

    /**
     * createEmail account
     *
     * @param createReqVO Email accountinformation
     * @return serial number
     */
    Long createMailAccount(@Valid MailAccountSaveReqVO createReqVO);

    /**
     * ReviseEmail account
     *
     * @param updateReqVO Email accountinformation
     */
    void updateMailAccount(@Valid MailAccountSaveReqVO updateReqVO);

    /**
     * deleteEmail account
     *
     * @param id serial number
     */
    void deleteMailAccount(Long id);

    /**
     * Batch DeleteEmail account
     *
     * @param ids serial numberList
     */
    void deleteMailAccountList(List<Long> ids);

    /**
     * GetEmail accountinformation
     *
     * @param id serial number
     * @return Email accountinformation
     */
    MailAccountDO getMailAccount(Long id);

    /**
     * Get from cacheEmail account
     *
     * @param id serial number
     * @return Email account
     */
    MailAccountDO getMailAccountFromCache(Long id);

    /**
     * GetEmail accountPaginationinformation
     *
     * @param pageReqVO Email accountPagination parameters
     * @return Email accountPaginationinformation
     */
    PageResult<MailAccountDO> getMailAccountPage(MailAccountPageReqVO pageReqVO);

    /**
     * Get email array information
     *
     * @return Email accountinformationArray
     */
    List<MailAccountDO> getMailAccountList();

}
