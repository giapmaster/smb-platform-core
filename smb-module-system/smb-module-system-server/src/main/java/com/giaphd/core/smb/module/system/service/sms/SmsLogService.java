package com.giaphd.core.smb.module.system.service.sms;

import java.time.LocalDateTime;
import java.util.Map;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.controller.admin.sms.vo.log.SmsLogPageReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.sms.SmsLogDO;
import com.giaphd.core.smb.module.system.dal.dataobject.sms.SmsTemplateDO;

/**
 * SMS log Service interface
 *
 * @author zzf
 * @since 13:48 2021/3/2
 */
public interface SmsLogService {

    /**
     * createSMS log
     *
     * @param mobile Phone number
     * @param userId User number
     * @param userType User Type
     * @param isSend Whether to send
     * @param template SMS template
     * @param templateContent SMS content
     * @param templateParams SMS parameters
     * @return Send log number
     */
    Long createSmsLog(String mobile, Long userId, Integer userType, Boolean isSend,
                      SmsTemplateDO template, String templateContent, Map<String, Object> templateParams);

    /**
     * Result of the update log
     *
     * @param id Log number
     * @param success Is the sending successful?
     * @param apiSendCode Short message API Encoding of the send result
     * @param apiSendMsg Short message API Tip of failure to send
     * @param apiRequestId Short message API Send the returned unique request ID
     * @param apiSerialNo Short message API Send the returned sequence number
     */
    void updateSmsSendResult(Long id, Boolean success,
                             String apiSendCode, String apiSendMsg,
                             String apiRequestId, String apiSerialNo);

    /**
     * Received results of update log
     *
     * @param id Log number
     * @param apiSerialNo Send number
     * @param success Whether the reception is successful
     * @param receiveTime User reception time
     * @param apiReceiveCode API The encoding of the received result
     * @param apiReceiveMsg API Description of the received result
     */
    void updateSmsReceiveResult(Long id, String apiSerialNo, Boolean success,
                                LocalDateTime receiveTime, String apiReceiveCode, String apiReceiveMsg);

    /**
     * getSMS logPagination
     *
     * @param pageReqVO Pagination query
     * @return SMS logPagination
     */
    PageResult<SmsLogDO> getSmsLogPage(SmsLogPageReqVO pageReqVO);

}
