package com.giaphd.core.smb.module.system.service.sms;

import java.util.List;
import java.util.Map;

import com.giaphd.core.smb.module.system.mq.message.sms.SmsSendMessage;

/**
 * Send SMS Service interface
 *
 * @author Taro path source code
 */
public interface SmsSendService {

    /**
     * Send a single text message to the user in the management background
     *
     * exist mobile When empty, use userId Load the corresponding administrator's mobile number
     *
     * @param mobile Phone number
     * @param userId User number
     * @param templateCode SMS template number
     * @param templateParams SMS template parameters
     * @return Send log number
     */
    Long sendSingleSmsToAdmin(String mobile, Long userId,
                              String templateCode, Map<String, Object> templateParams);

    /**
     * Send a single text message to the user APP Users
     *
     * exist mobile When empty, use userId addloadcorrespondmemberofPhone number
     *
     * @param mobile Phone number
     * @param userId User number
     * @param templateCode SMS template number
     * @param templateParams SMS template parameters
     * @return Send log number
     */
    Long sendSingleSmsToMember(String mobile, Long userId,
                               String templateCode, Map<String, Object> templateParams);

    /**
     * Send a single text message to the user
     *
     * @param mobile Phone number
     * @param userId User number
     * @param userType User Type
     * @param templateCode SMS template number
     * @param templateParams SMS template parameters
     * @return Send log number
     */
    Long sendSingleSms(String mobile, Long userId, Integer userType,
                       String templateCode, Map<String, Object> templateParams);

    default void sendBatchSms(List<String> mobiles, List<Long> userIds, Integer userType,
                              String templateCode, Map<String, Object> templateParams) {
        throw new UnsupportedOperationException("This operation is not supported for the time being, you can implement this function if you are interested!");
    }

    /**
     * PersistenceOKrealjustofSend SMS
     * Note that this method is only provided to MQ Consumer use
     *
     * @param message Short message
     */
    void doSendSms(SmsSendMessage message);

    /**
     * catchreceiveShort messageofcatchreceiveresult
     *
     * @param channelCode Channel coding
     * @param text Results
     * @throws Throwable When processing fails, an exception is thrown
     */
    void receiveSmsStatus(String channelCode, String text) throws Throwable;

}
