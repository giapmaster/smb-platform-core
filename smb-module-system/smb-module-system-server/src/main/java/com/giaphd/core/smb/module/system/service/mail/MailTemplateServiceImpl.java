package com.giaphd.core.smb.module.system.service.mail;

import static com.giaphd.core.smb.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.MAIL_TEMPLATE_CODE_EXISTS;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.MAIL_TEMPLATE_NOT_EXISTS;

import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.module.system.controller.admin.mail.vo.template.MailTemplatePageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.mail.vo.template.MailTemplateSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.mail.MailTemplateDO;
import com.giaphd.core.smb.module.system.dal.mysql.mail.MailTemplateMapper;
import com.giaphd.core.smb.module.system.dal.redis.RedisKeyConstants;
import com.google.common.annotations.VisibleForTesting;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.ReUtil;
import cn.hutool.core.util.StrUtil;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

/**
 * Email template Service Implementation Class
 *
 * @author wangjingyi
 * @since 2022-03-21
 */
@Service
@Validated
@Slf4j
public class MailTemplateServiceImpl implements MailTemplateService {

    /**
     * Regular expression, match {} Variables in
     */
    private static final Pattern PATTERN_PARAMS = Pattern.compile("\\{(.*Tree)}");

    @Resource
    private MailTemplateMapper mailTemplateMapper;

    @Override
    public Long createMailTemplate(MailTemplateSaveReqVO createReqVO) {
        // check code Is it unique or not
        validateCodeUnique(null, createReqVO.getCode());

        // insert
        MailTemplateDO template = BeanUtils.toBean(createReqVO, MailTemplateDO.class)
                .setParams(parseTemplateContentParams(createReqVO.getContent()));
        mailTemplateMapper.insert(template);
        return template.getId();
    }

    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.MAIL_TEMPLATE,
            allEntries = true) // allEntries Clear all caches because it may be modified to code Fields are difficult to clean
    public void updateMailTemplate(@Valid MailTemplateSaveReqVO updateReqVO) {
        // checkwhetherexist
        validateMailTemplateExists(updateReqVO.getId());
        // check code Is it unique or not
        validateCodeUnique(updateReqVO.getId(),updateReqVO.getCode());

        // renew
        MailTemplateDO updateObj = BeanUtils.toBean(updateReqVO, MailTemplateDO.class)
                .setParams(parseTemplateContentParams(updateReqVO.getContent()));
        mailTemplateMapper.updateById(updateObj);
    }

    @VisibleForTesting
    void validateCodeUnique(Long id, String code) {
        MailTemplateDO template = mailTemplateMapper.selectByCode(code);
        if (template == null) {
            return;
        }
        // exist template In case of record
        if (id == null // When new, the instructions are repeated
                || ObjUtil.notEqual(id, template.getId())) { // renewhour，if id Inconsistent, repeated
            throw exception(MAIL_TEMPLATE_CODE_EXISTS);
        }
    }

    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.MAIL_TEMPLATE,
            allEntries = true) // allEntries Clear all caches because id Not a direct cache code, difficult to clean
    public void deleteMailTemplate(Long id) {
        // checkwhetherexist
        validateMailTemplateExists(id);

        // delete
        mailTemplateMapper.deleteById(id);
    }

    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.MAIL_TEMPLATE,
            allEntries = true) // allEntries Clear all caches because id Not a direct cache code, difficult to clean
    public void deleteMailTemplateList(List<Long> ids) {
        mailTemplateMapper.deleteByIds(ids);
    }

    private void validateMailTemplateExists(Long id) {
        if (mailTemplateMapper.selectById(id) == null) {
            throw exception(MAIL_TEMPLATE_NOT_EXISTS);
        }
    }

    @Override
    public MailTemplateDO getMailTemplate(Long id) {return mailTemplateMapper.selectById(id);}

    @Override
    @Cacheable(value = RedisKeyConstants.MAIL_TEMPLATE, key = "#code", unless = "#result == null")
    public MailTemplateDO getMailTemplateByCodeFromCache(String code) {
        return mailTemplateMapper.selectByCode(code);
    }

    @Override
    public PageResult<MailTemplateDO> getMailTemplatePage(MailTemplatePageReqVO pageReqVO) {
        return mailTemplateMapper.selectPage(pageReqVO);
    }

    @Override
    public List<MailTemplateDO> getMailTemplateList() {return mailTemplateMapper.selectList();}

    @Override
    public String formatMailTemplateContent(String content, Map<String, Object> params) {
        return StrUtil.format(content, params);
    }

    @Override
    public long getMailTemplateCountByAccountId(Long accountId) {
        return mailTemplateMapper.selectCountByAccountId(accountId);
    }

    /**
     * Obtain the parameters in the mail template, like {key}
     *
     * @param content content
     * @return Parameter list
     */
    private List<String> parseTemplateContentParams(String content) {
        return ReUtil.findAllGroup1(PATTERN_PARAMS, content);
    }

}
