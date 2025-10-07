package com.giaphd.core.smb.module.system.service.mail;

import java.util.Collection;
import java.util.Map;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.controller.admin.mail.vo.log.MailLogPageReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.mail.MailAccountDO;
import com.giaphd.core.smb.module.system.dal.dataobject.mail.MailLogDO;
import com.giaphd.core.smb.module.system.dal.dataobject.mail.MailTemplateDO;

/**
 * Email Log Service interface
 *
 * @author wangjingyi
 * @since 2022-03-21
 */
public interface MailLogService {

    /**
     * Email LogPagination
     *
     * @param pageVO Pagination parameters
     * @return Pagination results
     */
    PageResult<MailLogDO> getMailLogPage(MailLogPageReqVO pageVO);

    /**
     * getSpecifyserial numberofEmail Log
     *
     * @param id Log number
     * @return Email Log
     */
    MailLogDO getMailLog(Long id);

    /**
     * createEmail Log
     *
     * @param userId          User code
     * @param userType        User Type
     * @param toMails         Recipient email
     * @param ccMails         Recipient email
     * @param bccMails        Recipient email
     * @param account         Email account information
     * @param template        Template information
     * @param templateContent Template content
     * @param templateParams  Template parameters
     * @param isSend          Whether the sending is successful
     * @return Log number
     */
    Long createMailLog(Long userId, Integer userType,
                       Collection<String> toMails, Collection<String> ccMails, Collection<String> bccMails,
                       MailAccountDO account, MailTemplateDO template,
                       String templateContent, Map<String, Object> templateParams, Boolean isSend);

    /**
     * Update email send results
     *
     * @param logId  Log number
     * @param messageId Message number after sending
     * @param exception Send exception
     */
    void updateMailSendResult(Long logId, String messageId, Exception exception);

}
