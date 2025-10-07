package com.giaphd.core.smb.module.system.service.sms;

import static com.giaphd.core.smb.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.SMS_CHANNEL_NOT_EXISTS;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.SMS_SEND_MOBILE_NOT_EXISTS;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.SMS_SEND_MOBILE_TEMPLATE_PARAM_MISS;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.SMS_SEND_TEMPLATE_NOT_EXISTS;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.giaphd.core.smb.framework.common.core.KeyValue;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.datapermission.core.annotation.DataPermission;
import com.giaphd.core.smb.module.system.dal.dataobject.sms.SmsChannelDO;
import com.giaphd.core.smb.module.system.dal.dataobject.sms.SmsTemplateDO;
import com.giaphd.core.smb.module.system.dal.dataobject.user.AdminUserDO;
import com.giaphd.core.smb.module.system.framework.sms.core.client.SmsClient;
import com.giaphd.core.smb.module.system.framework.sms.core.client.dto.SmsReceiveRespDTO;
import com.giaphd.core.smb.module.system.framework.sms.core.client.dto.SmsSendRespDTO;
import com.giaphd.core.smb.module.system.mq.message.sms.SmsSendMessage;
import com.giaphd.core.smb.module.system.mq.producer.sms.SmsProducer;
import com.giaphd.core.smb.module.system.service.member.MemberService;
import com.giaphd.core.smb.module.system.service.user.AdminUserService;
import com.google.common.annotations.VisibleForTesting;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.exceptions.ExceptionUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;

/**
 * Send SMS Service Implementation of sending
 *
 * @author Taro path source code
 */
@Service
@Slf4j
public class SmsSendServiceImpl implements SmsSendService {

    @Resource
    private AdminUserService adminUserService;
    @Resource
    private MemberService memberService;
    @Resource
    private SmsChannelService smsChannelService;
    @Resource
    private SmsTemplateService smsTemplateService;
    @Resource
    private SmsLogService smsLogService;

    @Resource
    private SmsProducer smsProducer;

    @Override
    @DataPermission(enable = false) // No data permissions are required when sending text messages
    public Long sendSingleSmsToAdmin(String mobile, Long userId, String templateCode, Map<String, Object> templateParams) {
        // if mobile If empty, the mobile phone number corresponding to the user number is loaded
        if (StrUtil.isEmpty(mobile)) {
            AdminUserDO user = adminUserService.getUser(userId);
            if (user != null) {
                mobile = user.getMobile();
            }
        }
        // Perform sending
        return sendSingleSms(mobile, userId, UserTypeEnum.ADMIN.getValue(), templateCode, templateParams);
    }

    @Override
    public Long sendSingleSmsToMember(String mobile, Long userId, String templateCode, Map<String, Object> templateParams) {
        // if mobile If empty, the mobile phone number corresponding to the user number is loaded
        if (StrUtil.isEmpty(mobile)) {
            mobile = memberService.getMemberUserMobile(userId);
        }
        // Perform sending
        return sendSingleSms(mobile, userId, UserTypeEnum.MEMBER.getValue(), templateCode, templateParams);
    }

    @Override
    public Long sendSingleSms(String mobile, Long userId, Integer userType,
                              String templateCode, Map<String, Object> templateParams) {
        // Verify whether the SMS template is legal
        SmsTemplateDO template = validateSmsTemplate(templateCode);
        // Verify whether the SMS channel is legal
        SmsChannelDO smsChannel = validateSmsChannel(template.getChannelId());

        // Verify whether the mobile phone number exists
        mobile = validateMobile(mobile);
        // Build ordered template parameters。Why is placed in this position? To ensure the correctness of template parameters in advance, rather than inserting the sending log
        List<KeyValue<String, Object>> newTemplateParams = buildTemplateParams(template, templateParams);

        // Create a send log。iftemplatequiltbanuse，butNosendShort message，Log only
        Boolean isSend = CommonStatusEnum.ENABLE.getStatus().equals(template.getStatus())
                && CommonStatusEnum.ENABLE.getStatus().equals(smsChannel.getStatus());
        String content = smsTemplateService.formatSmsTemplateContent(template.getContent(), templateParams);
        Long sendLogId = smsLogService.createSmsLog(mobile, userId, userType, isSend, template, content, templateParams);

        // send MQ information，differentstepPerform sendingShort message
        if (isSend) {
            smsProducer.sendSmsSendMessage(sendLogId, mobile, template.getChannelId(),
                    template.getApiTemplateId(), newTemplateParams);
        }
        return sendLogId;
    }

    @VisibleForTesting
    SmsChannelDO validateSmsChannel(Long channelId) {
        // Get a text message template。Take from cache with efficiency
        SmsChannelDO channelDO = smsChannelService.getSmsChannel(channelId);
        // The text message template does not exist
        if (channelDO == null) {
            throw exception(SMS_CHANNEL_NOT_EXISTS);
        }
        return channelDO;
    }

    @VisibleForTesting
    SmsTemplateDO validateSmsTemplate(String templateCode) {
        // Get a text message template。Take from cache with efficiency
        SmsTemplateDO template = smsTemplateService.getSmsTemplateByCodeFromCache(templateCode);
        // The text message template does not exist
        if (template == null) {
            throw exception(SMS_SEND_TEMPLATE_NOT_EXISTS);
        }
        return template;
    }

    /**
     * Process the parameter template into an orderly KeyValue Array
     * <p>
     * The reason is that some SMS platforms are not used key As parameter，andyesArrayDownStandard，For example <a href="https://cloud.tencent.com/document/product/382/39023">Tencent Cloud</a>
     *
     * @param template       SMS template
     * @param templateParams Original parameters
     * @return Processed parameters
     */
    @VisibleForTesting
    List<KeyValue<String, Object>> buildTemplateParams(SmsTemplateDO template, Map<String, Object> templateParams) {
        return template.getParams().stream().map(key -> {
            Object value = templateParams.get(key);
            if (value == null) {
                throw exception(SMS_SEND_MOBILE_TEMPLATE_PARAM_MISS, key);
            }
            return new KeyValue<>(key, value);
        }).collect(Collectors.toList());
    }

    @VisibleForTesting
    public String validateMobile(String mobile) {
        if (StrUtil.isEmpty(mobile)) {
            throw exception(SMS_SEND_MOBILE_NOT_EXISTS);
        }
        return mobile;
    }

    @Override
    public void doSendSms(SmsSendMessage message) {
        // Obtain channel corresponding SmsClient Client
        SmsClient smsClient = smsChannelService.getSmsClient(message.getChannelId());
        Assert.notNull(smsClient, "Short messageClient({}) Does not exist", message.getChannelId());
        // sendShort message
        try {
            SmsSendRespDTO sendResponse = smsClient.sendSms(message.getLogId(), message.getMobile(),
                    message.getApiTemplateId(), message.getTemplateParams());
            smsLogService.updateSmsSendResult(message.getLogId(), sendResponse.getSuccess(),
                    sendResponse.getApiCode(), sendResponse.getApiMsg(),
                    sendResponse.getApiRequestId(), sendResponse.getSerialNo());
        } catch (Throwable ex) {
            log.error("[doSendSms][sendShort messageabnormal，Log number({})]", message.getLogId(), ex);
            smsLogService.updateSmsSendResult(message.getLogId(), false,
                    "EXCEPTION", ExceptionUtil.getRootCauseMessage(ex), null, null);
        }
    }

    @Override
    public void receiveSmsStatus(String channelCode, String text) throws Throwable {
        // Obtain channel corresponding SmsClient Client
        SmsClient smsClient = smsChannelService.getSmsClient(channelCode);
        Assert.notNull(smsClient, "Short messageClient({}) Does not exist", channelCode);
        // Analyze content
        List<SmsReceiveRespDTO> receiveResults = smsClient.parseSmsReceiveStatus(text);
        if (CollUtil.isEmpty(receiveResults)) {
            return;
        }
        // Update the receipt result of SMS log. Because the quantity is generally not large, use it first for Loop update
        receiveResults.forEach(result -> smsLogService.updateSmsReceiveResult(result.getLogId(), result.getSerialNo(),
                result.getSuccess(), result.getReceiveTime(), result.getErrorCode(), result.getErrorMsg()));
    }

}
