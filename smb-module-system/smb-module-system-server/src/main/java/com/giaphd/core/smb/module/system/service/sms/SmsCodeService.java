package com.giaphd.core.smb.module.system.service.sms;

import com.giaphd.core.smb.framework.common.exception.ServiceException;
import com.giaphd.core.smb.module.system.api.sms.dto.code.SmsCodeSendReqDTO;
import com.giaphd.core.smb.module.system.api.sms.dto.code.SmsCodeUseReqDTO;
import com.giaphd.core.smb.module.system.api.sms.dto.code.SmsCodeValidateReqDTO;

import jakarta.validation.Valid;

/**
 * SMS verification code Service interface
 *
 * @author Taro path source code
 */
public interface SmsCodeService {

    /**
     * createSMS verification code，And send
     *
     * @param reqDTO Send a request
     */
    void sendSmsCode(@Valid SmsCodeSendReqDTO reqDTO);

    /**
     * TestcertificateSMS verification code，And use
     * If correct, mark the verification code as used
     * If it is wrong, throw {@link ServiceException} abnormal
     *
     * @param reqDTO Usage Request
     */
    void useSmsCode(@Valid SmsCodeUseReqDTO reqDTO);

    /**
     * Check if the verification code is valid
     *
     * @param reqDTO Verification request
     */
    void validateSmsCode(@Valid SmsCodeValidateReqDTO reqDTO);

}
