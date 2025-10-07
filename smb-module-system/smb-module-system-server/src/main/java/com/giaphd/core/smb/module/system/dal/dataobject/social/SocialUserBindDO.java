package com.giaphd.core.smb.module.system.dal.dataobject.social;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Social user binding
 * Right now {@link SocialUserDO} and UserDO The association table
 *
 * @author Taro path source code
 */
@TableName(value = "system_social_user_bind", autoResultMap = true)
@KeySequence("system_social_user_bind_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SocialUserBindDO extends BaseDO {

    /**
     * serial number
     */
    @TableId
    private Long id;
    /**
     * RelatedUsersserial number
     *
     * Related UserDO ofserial number
     */
    private Long userId;
    /**
     * User Type
     *
     * enumerate {@link UserTypeEnum}
     */
    private Integer userType;

    /**
     * Social platformuserserial number
     *
     * Related {@link SocialUserDO#getId()}
     */
    private Long socialUserId;
    /**
     * Types of social platforms
     *
     * redundancy {@link SocialUserDO#getType()}
     */
    private Integer socialType;

}
