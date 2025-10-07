package com.giaphd.core.smb.module.system.service.mail;

import java.util.Collection;
import java.util.Map;

import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.module.system.mq.message.mail.MailSendMessage;

/**
 * Email Send Service interface
 *
 * @author wangjingyi
 * @since 2022-03-21
 */
public interface MailSendService {

    /**
     * Send a single email to the user in the management background
     *
     * @param userId User code
     * @param toMails Incoming email
     * @param ccMails Cc email
     * @param bccMails Secure email address
     * @param templateCode Email template encoding
     * @param templateParams Mail template parameters
     * @return Send log number
     */
    default Long sendSingleMailToAdmin(Long userId,
                                       Collection<String> toMails, Collection<String> ccMails, Collection<String> bccMails,
                                       String templateCode, Map<String, Object> templateParams) {
        return sendSingleMail(toMails, ccMails, bccMails, userId, UserTypeEnum.ADMIN.getValue(),
                templateCode, templateParams);
    }

    /**
     * Send a single email to the user APP Users
     *
     * @param userId User code
     * @param toMails Incoming email
     * @param ccMails Cc email
     * @param bccMails Secure email address
     * @param templateCode Email template encoding
     * @param templateParams Mail template parameters
     * @return Send log number
     */
    default Long sendSingleMailToMember(Long userId,
                                        Collection<String> toMails, Collection<String> ccMails, Collection<String> bccMails,
                                        String templateCode, Map<String, Object> templateParams) {
        return sendSingleMail(toMails, ccMails, bccMails, userId, UserTypeEnum.MEMBER.getValue(),
                templateCode, templateParams);
    }

    /**
     * Send a single email
     *
     * @param toMails Incoming email
     * @param ccMails Cc email
     * @param bccMails Secure email address
     * @param userId User number
     * @param userType User Type
     * @param templateCode Email template encoding
     * @param templateParams Mail template parameters
     * @return Send log number
     */
    Long sendSingleMail(Collection<String> toMails, Collection<String> ccMails, Collection<String> bccMails,
                        Long userId, Integer userType,
                        String templateCode, Map<String, Object> templateParams);

    /**
     * PersistenceOKrealjustofEmail Send
     * Note that this method is only provided to MQ Consumer use
     *
     * @param message mail
     */
    void doSendMail(MailSendMessage message);

}
