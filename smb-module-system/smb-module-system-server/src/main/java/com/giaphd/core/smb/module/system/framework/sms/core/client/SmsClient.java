package com.giaphd.core.smb.module.system.framework.sms.core.client;

import java.util.List;

import com.giaphd.core.smb.framework.common.core.KeyValue;
import com.giaphd.core.smb.module.system.framework.sms.core.client.dto.SmsReceiveRespDTO;
import com.giaphd.core.smb.module.system.framework.sms.core.client.dto.SmsSendRespDTO;
import com.giaphd.core.smb.module.system.framework.sms.core.client.dto.SmsTemplateRespDTO;

/**
 * SMS client, used to connect to each SMS platform SDK, realize functions such as SMS sending
 *
 * @author zzf
 * @since 2021/1/25 14:14
 */
public interface SmsClient {

    /**
     * Obtain channel number
     *
     * @return Channel number
     */
    Long getId();

    /**
     * Send a message
     *
     * @param logId Log number
     * @param mobile Phone number
     * @param apiTemplateId Short message API Template number
     * @param templateParams Short messageTemplate parameters。pass List Array, ensure the order of parameters
     * @return Short messagesendresult
     */
    SmsSendRespDTO sendSms(Long logId, String mobile, String apiTemplateId,
                           List<KeyValue<String, Object>> templateParams) throws Throwable;

    /**
     * untieAnalysiscatchreceiveShort messageofcatchreceiveresult
     *
     * @param text result
     * @return resultcontent
     * @throws Throwable When parsing text When an exception occurs, an exception will be thrown
     */
    List<SmsReceiveRespDTO> parseSmsReceiveStatus(String text) throws Throwable;

    /**
     * QuerySpecifyofShort messagetemplate
     *
     * If the query fails, return null null
     *
     * @param apiTemplateId Short message API Template number
     * @return Short messagetemplate
     */
    SmsTemplateRespDTO getSmsTemplate(String apiTemplateId) throws Throwable;

}
