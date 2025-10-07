package com.giaphd.core.smb.module.system.enums.sms;

import java.util.Arrays;

import com.giaphd.core.smb.framework.common.core.ArrayValuable;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Enumeration of user SMS verification code sending scenarios
 *
 * @author Taro path source code
 */
@Getter
@AllArgsConstructor
public enum SmsSceneEnum implements ArrayValuable<Integer> {

    MEMBER_LOGIN(1, "user-sms-login", "Member Users - Log in with mobile phone number"),
    MEMBER_UPDATE_MOBILE(2, "user-update-mobile", "Member Users - Modify your phone"),
    MEMBER_UPDATE_PASSWORD(3, "user-update-password", "Member Users - Modify password"),
    MEMBER_RESET_PASSWORD(4, "user-reset-password", "Member Users - forget the password"),

    ADMIN_MEMBER_LOGIN(21, "admin-sms-login", "Backend user - Mobile phone number login"),
    ADMIN_MEMBER_REGISTER(22, "admin-sms-register", "Backend user - Mobile phone number registration"),
    ADMIN_MEMBER_RESET_PASSWORD(23, "admin-reset-password", "Backend user - forget the password");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(SmsSceneEnum::getScene).toArray(Integer[]::new);

    /**
     * Verify the number of the scenario
     */
    private final Integer scene;
    /**
     * Template encoding
     */
    private final String templateCode;
    /**
     * describe
     */
    private final String description;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static SmsSceneEnum getCodeByScene(Integer scene) {
        return ArrayUtil.firstMatch(sceneEnum -> sceneEnum.getScene().equals(scene),
                values());
    }

}
