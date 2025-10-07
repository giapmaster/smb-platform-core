package com.giaphd.core.smb.module.system.service.sms;

import java.util.List;
import java.util.Map;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.controller.admin.sms.vo.template.SmsTemplatePageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.sms.vo.template.SmsTemplateSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.sms.SmsTemplateDO;

import jakarta.validation.Valid;

/**
 * SMS template Service interface
 *
 * @author zzf
 * @since 2021/1/25 9:24
 */
public interface SmsTemplateService {

    /**
     * createSMS template
     *
     * @param createReqVO Create information
     * @return serial number
     */
    Long createSmsTemplate(@Valid SmsTemplateSaveReqVO createReqVO);

    /**
     * renewSMS template
     *
     * @param updateReqVO Update information
     */
    void updateSmsTemplate(@Valid SmsTemplateSaveReqVO updateReqVO);

    /**
     * deleteSMS template
     *
     * @param id serial number
     */
    void deleteSmsTemplate(Long id);

    /**
     * Batch DeleteSMS template
     *
     * @param ids serial numberArray
     */
    void deleteSmsTemplateList(List<Long> ids);

    /**
     * getSMS template
     *
     * @param id serial number
     * @return SMS template
     */
    SmsTemplateDO getSmsTemplate(Long id);

    /**
     * getSMS template，From cache
     *
     * @param code Template encoding
     * @return SMS template
     */
    SmsTemplateDO getSmsTemplateByCodeFromCache(String code);

    /**
     * getSMS templatePagination
     *
     * @param pageReqVO Pagination query
     * @return SMS templatePagination
     */
    PageResult<SmsTemplateDO> getSmsTemplatePage(SmsTemplatePageReqVO pageReqVO);

    /**
     * getSpecifySMS channelDownofSMS templatequantity
     *
     * @param channelId SMS channelserial number
     * @return quantity
     */
    Long getSmsTemplateCountByChannelId(Long channelId);

    /**
     * Format text message content
     *
     * @param content SMS templateofcontent
     * @param params Content parameters
     * @return Formatted content
     */
    String formatSmsTemplateContent(String content, Map<String, Object> params);

}
