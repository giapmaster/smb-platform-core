package com.giaphd.core.smb.module.system.service.member;

/**
 * Member Service interface
 *
 * @author Taro path source code
 */
public interface MemberService {

    /**
     * Obtain the mobile number of the member user
     *
     * @param id Member User Number
     * @return phone number
     */
    String getMemberUserMobile(Long id);

    /**
     * Obtain the email address of the member user
     *
     * @param id Member User Number
     * @return Mail
     */
    String getMemberUserEmail(Long id);

}
