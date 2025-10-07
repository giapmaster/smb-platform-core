package com.giaphd.core.smb.module.system.service.sms;

import static cn.hutool.core.util.RandomUtil.randomInt;
import static com.giaphd.core.smb.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.giaphd.core.smb.framework.common.util.date.DateUtils.isToday;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.SMS_CODE_EXCEED_SEND_MAXIMUM_QUANTITY_PER_DAY;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.SMS_CODE_EXPIRED;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.SMS_CODE_NOT_FOUND;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.SMS_CODE_SEND_TOO_FAST;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.SMS_CODE_USED;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.giaphd.core.smb.module.system.api.sms.dto.code.SmsCodeSendReqDTO;
import com.giaphd.core.smb.module.system.api.sms.dto.code.SmsCodeUseReqDTO;
import com.giaphd.core.smb.module.system.api.sms.dto.code.SmsCodeValidateReqDTO;
import com.giaphd.core.smb.module.system.dal.dataobject.sms.SmsCodeDO;
import com.giaphd.core.smb.module.system.dal.mysql.sms.SmsCodeMapper;
import com.giaphd.core.smb.module.system.enums.sms.SmsSceneEnum;
import com.giaphd.core.smb.module.system.framework.sms.config.SmsCodeProperties;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.map.MapUtil;
import jakarta.annotation.Resource;

/**
 * SMS verification code Service Implementation Class
 *
 * @author Taro path source code
 */
@Service
@Validated
public class SmsCodeServiceImpl implements SmsCodeService {

    @Resource
    private SmsCodeProperties smsCodeProperties;

    @Resource
    private SmsCodeMapper smsCodeMapper;

    @Resource
    private SmsSendService smsSendService;

    @Override
    public void sendSmsCode(SmsCodeSendReqDTO reqDTO) {
        SmsSceneEnum sceneEnum = SmsSceneEnum.getCodeByScene(reqDTO.getScene());
        Assert.notNull(sceneEnum, "Verification code scenario({}) Configuration not found", reqDTO.getScene());
        // Create a verification code
        String code = createSmsCode(reqDTO.getMobile(), reqDTO.getScene(), reqDTO.getCreateIp());
        // Send verification code
        smsSendService.sendSingleSms(reqDTO.getMobile(), null, null,
                sceneEnum.getTemplateCode(), MapUtil.of("code", code));
    }

    private String createSmsCode(String mobile, Integer scene, String ip) {
        // checkIs it OKbySend verification code，No need to filter the scene
        SmsCodeDO lastSmsCode = smsCodeMapper.selectLastByMobile(mobile, null, null);
        if (lastSmsCode != null) {
            if (LocalDateTimeUtil.between(lastSmsCode.getCreateTime(), LocalDateTime.now()).toMillis()
                    < smsCodeProperties.getSendFrequency().toMillis()) { // Send too frequently
                throw exception(SMS_CODE_SEND_TOO_FAST);
            }
            if (isToday(lastSmsCode.getCreateTime()) && // It must be today to calculate that the upper limit of the day is exceeded
                    lastSmsCode.getTodayIndex() >= smsCodeProperties.getSendMaximumQuantityPerDay()) { // Exceeded the maximum limit for sending on that day。
                throw exception(SMS_CODE_EXCEED_SEND_MAXIMUM_QUANTITY_PER_DAY);
            }
            // TODO Taro: Raise, each IP Number of sends per day
            // TODO Taro: Raise, each IP Number of sendable per hour
        }

        // Create a verification coderememberrecord
        String code = String.format("%0" + smsCodeProperties.getEndCode().toString().length() + "d",
                randomInt(smsCodeProperties.getBeginCode(), smsCodeProperties.getEndCode() + 1));
        SmsCodeDO newSmsCode = SmsCodeDO.builder().mobile(mobile).code(code).scene(scene)
                .todayIndex(lastSmsCode != null && isToday(lastSmsCode.getCreateTime()) ? lastSmsCode.getTodayIndex() + 1 : 1)
                .createIp(ip).used(false).build();
        smsCodeMapper.insert(newSmsCode);
        return code;
    }

    @Override
    public void useSmsCode(SmsCodeUseReqDTO reqDTO) {
        // Check whether the verification code is valid
        SmsCodeDO lastSmsCode = validateSmsCode0(reqDTO.getMobile(), reqDTO.getCode(), reqDTO.getScene());
        // Use verification code
        smsCodeMapper.updateById(SmsCodeDO.builder().id(lastSmsCode.getId())
                .used(true).usedTime(LocalDateTime.now()).usedIp(reqDTO.getUsedIp()).build());
    }

    @Override
    public void validateSmsCode(SmsCodeValidateReqDTO reqDTO) {
        validateSmsCode0(reqDTO.getMobile(), reqDTO.getCode(), reqDTO.getScene());
    }

    private SmsCodeDO validateSmsCode0(String mobile, String code, Integer scene) {
        // Verification code
        SmsCodeDO lastSmsCode = smsCodeMapper.selectLastByMobile(mobile, code, scene);
        // If the verification code does not exist, an exception will be thrown.
        if (lastSmsCode == null) {
            throw exception(SMS_CODE_NOT_FOUND);
        }
        // Time exceeded
        if (LocalDateTimeUtil.between(lastSmsCode.getCreateTime(), LocalDateTime.now()).toMillis()
                >= smsCodeProperties.getExpireTimes().toMillis()) { // Verification code has expired
            throw exception(SMS_CODE_EXPIRED);
        }
        // Determine whether the verification code has been used
        if (Boolean.TRUE.equals(lastSmsCode.getUsed())) {
            throw exception(SMS_CODE_USED);
        }
        return lastSmsCode;
    }

}
