package com.giaphd.core.smb.module.system.service.mail;

import java.util.List;
import java.util.Map;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.controller.admin.mail.vo.template.MailTemplatePageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.mail.vo.template.MailTemplateSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.mail.MailTemplateDO;

import jakarta.validation.Valid;

/**
 * Email Template Service interface
 *
 * @author wangjingyi
 * @since 2022-03-21
 */
public interface MailTemplateService {

    /**
     * Email Templatecreate
     *
     * @param createReqVO Email information
     * @return serial number
     */
    Long createMailTemplate(@Valid MailTemplateSaveReqVO createReqVO);

    /**
     * Email TemplateRevise
     *
     * @param updateReqVO Email information
     */
    void updateMailTemplate(@Valid MailTemplateSaveReqVO updateReqVO);

    /**
     * Email Templatedelete
     *
     * @param id serial number
     */
    void deleteMailTemplate(Long id);

    /**
     * Batch DeleteEmail Template
     *
     * @param ids serial numberList
     */
    void deleteMailTemplateList(List<Long> ids);

    /**
     * GetEmail Template
     *
     * @param id serial number
     * @return Email Template
     */
    MailTemplateDO getMailTemplate(Long id);

    /**
     * GetEmail TemplatePagination
     *
     * @param pageReqVO Template information
     * @return Email TemplatePaginationinformation
     */
    PageResult<MailTemplateDO> getMailTemplatePage(MailTemplatePageReqVO pageReqVO);

    /**
     * Get an array of mail templates
     *
     * @return Template array
     */
    List<MailTemplateDO> getMailTemplateList();

    /**
     * Get from cacheEmail Template
     *
     * @param code Template encoding
     * @return Email Template
     */
    MailTemplateDO getMailTemplateByCodeFromCache(String code);

    /**
     * Email Templatecontentcombinebecome
     *
     * @param content Email Template
     * @param params Synthesis parameters
     * @return Formatted content
     */
    String formatMailTemplateContent(String content, Map<String, Object> params);

    /**
     * getSpecifymailaccountDownofEmail Templatequantity
     *
     * @param accountId accountserial number
     * @return quantity
     */
    long getMailTemplateCountByAccountId(Long accountId);

}
