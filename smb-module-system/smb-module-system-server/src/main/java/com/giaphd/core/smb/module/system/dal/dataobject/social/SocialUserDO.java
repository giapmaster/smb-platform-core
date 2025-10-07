package com.giaphd.core.smb.module.system.dal.dataobject.social;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.module.system.enums.social.SocialTypeEnum;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Social (three-party) users
 *
 * @author weir
 */
@TableName(value = "system_social_user", autoResultMap = true)
@KeySequence("system_social_user_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SocialUserDO extends BaseDO {

    /**
     * Auto-increment primary key
     */
    @TableId
    private Long id;
    /**
     * Types of social platforms
     *
     * enumerate {@link SocialTypeEnum}
     */
    private Integer type;

    /**
     * social contact openid
     */
    private String openid;
    /**
     * social contact token
     */
    private String token;
    /**
     * original Token Data, usually JSON Format
     */
    private String rawTokenInfo;

    /**
     * User nickname
     */
    private String nickname;
    /**
     * User profile picture
     */
    private String avatar;
    /**
     * originaluserData, usually JSON Format
     */
    private String rawUserInfo;

    /**
     * Last certification code
     */
    private String code;
    /**
     * Last certification state
     */
    private String state;

}


