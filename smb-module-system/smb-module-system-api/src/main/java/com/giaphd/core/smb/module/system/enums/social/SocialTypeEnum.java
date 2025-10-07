package com.giaphd.core.smb.module.system.enums.social;

import java.util.Arrays;

import com.giaphd.core.smb.framework.common.core.ArrayValuable;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Type enumeration of social platforms
 *
 * @author Taro path source code
 */
@Getter
@AllArgsConstructor
public enum SocialTypeEnum implements ArrayValuable<Integer> {

    /**
     * Gitee
     *
     * @see <a href="https://gitee.com/api/v5/oauth_doc#/">Access to the document</a>
     */
    GITEE(10, "GITEE"),
    /**
     * Nail
     *
     * @see <a href="https://developers.dingtalk.com/document/app/obtain-identity-credentials">Access to the document</a>
     */
    DINGTALK(20, "DINGTALK"),

    /**
     * Enterprise WeChat
     *
     * @see <a href="https://xkcoding.com/2019/08/06/use-justauth-integration-wechat-enterprise.html">Access to the document</a>
     */
    WECHAT_ENTERPRISE(30, "WECHAT_ENTERPRISE"),
    /**
     * WeChat public platform - Mobile H5
     *
     * @see <a href="https://www.cnblogs.com/juewuzhe/p/11905461.html">Access to the document</a>
     */
    WECHAT_MP(31, "WECHAT_MP"),
    /**
     * WeChat Open Platform - Website application PC Scan the code to authorize login
     *
     * @see <a href="https://justauth.wiki/guide/oauth/wechat_open/#_2-Apply for developer qualification certification">Access to the document</a>
     */
    WECHAT_OPEN(32, "WECHAT_OPEN"),
    /**
     * WeChat applet
     *
     * @see <a href="https://developers.weixin.qq.com/miniprogram/dev/framework/open-ability/login.html">Access to the document</a>
     */
    WECHAT_MINI_PROGRAM(34, "WECHAT_MINI_PROGRAM"),
    ;

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(SocialTypeEnum::getType).toArray(Integer[]::new);

    /**
     * type
     */
    private final Integer type;
    /**
     * typeThe logo
     */
    private final String source;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static SocialTypeEnum valueOfType(Integer type) {
        return ArrayUtil.firstMatch(o -> o.getType().equals(type), values());
    }

}
