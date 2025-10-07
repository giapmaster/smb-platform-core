package com.giaphd.core.smb.module.system.service.notify;

import java.util.List;
import java.util.Map;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.controller.admin.notify.vo.template.NotifyTemplatePageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.notify.vo.template.NotifyTemplateSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.notify.NotifyTemplateDO;

import jakarta.validation.Valid;

/**
 * Site letter template Service interface
 *
 * @author xrcoder
 */
public interface NotifyTemplateService {

    /**
     * createSite letter template
     *
     * @param createReqVO Create information
     * @return serial number
     */
    Long createNotifyTemplate(@Valid NotifyTemplateSaveReqVO createReqVO);

    /**
     * renewSite letter template
     *
     * @param updateReqVO Update information
     */
    void updateNotifyTemplate(@Valid NotifyTemplateSaveReqVO updateReqVO);

    /**
     * deleteSite letter template
     *
     * @param id serial number
     */
    void deleteNotifyTemplate(Long id);

    /**
     * Batch DeleteSite letter template
     *
     * @param ids serial numberList
     */
    void deleteNotifyTemplateList(List<Long> ids);

    /**
     * getSite letter template
     *
     * @param id serial number
     * @return Site letter template
     */
    NotifyTemplateDO getNotifyTemplate(Long id);

    /**
     * Get the website message template from cache
     *
     * @param code Template encoding
     * @return Site letter template
     */
    NotifyTemplateDO getNotifyTemplateByCodeFromCache(String code);

    /**
     * getSite letter templatePagination
     *
     * @param pageReqVO Pagination query
     * @return Site letter templatePagination
     */
    PageResult<NotifyTemplateDO> getNotifyTemplatePage(NotifyTemplatePageReqVO pageReqVO);

    /**
     * Format the content of the website
     *
     * @param content Site letter templateofcontent
     * @param params Parameters of the content of the website
     * @return Formatted content
     */
    String formatNotifyTemplateContent(String content, Map<String, Object> params);

}
