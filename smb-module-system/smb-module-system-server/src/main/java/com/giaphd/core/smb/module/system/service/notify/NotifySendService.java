package com.giaphd.core.smb.module.system.service.notify;

import java.util.List;
import java.util.Map;

/**
 * Send in-site messages Service interface
 *
 * @author xrcoder
 */
public interface NotifySendService {

    /**
     * Send a single website message to the user in the management background
     *
     * exist mobile When empty, use userId Load the corresponding administrator's mobile number
     *
     * @param userId User number
     * @param templateCode SMS template number
     * @param templateParams SMS template parameters
     * @return Send log number
     */
    Long sendSingleNotifyToAdmin(Long userId,
                                 String templateCode, Map<String, Object> templateParams);
    /**
     * Send a single in-site message to the user APP Users
     *
     * exist mobile When empty, use userId Load the corresponding member's mobile number
     *
     * @param userId User number
     * @param templateCode Site letter template number
     * @param templateParams Site message template parameters
     * @return Send log number
     */
    Long sendSingleNotifyToMember(Long userId,
                                  String templateCode, Map<String, Object> templateParams);

    /**
     * Send a single in-site message to the user
     *
     * @param userId User number
     * @param userType User Type
     * @param templateCode Site letter template number
     * @param templateParams Site message template parameters
     * @return Send log number
     */
    Long sendSingleNotify( Long userId, Integer userType,
                           String templateCode, Map<String, Object> templateParams);

    default void sendBatchNotify(List<String> mobiles, List<Long> userIds, Integer userType,
                                 String templateCode, Map<String, Object> templateParams) {
        throw new UnsupportedOperationException("This operation is not supported for the time being, you can implement this function if you are interested!");
    }

}
