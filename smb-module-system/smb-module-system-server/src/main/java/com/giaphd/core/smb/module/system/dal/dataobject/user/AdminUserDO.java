package com.giaphd.core.smb.module.system.dal.dataobject.user;

import java.time.LocalDateTime;
import java.util.Set;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.tenant.core.db.TenantBaseDO;
import com.giaphd.core.smb.module.system.enums.common.SexEnum;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Manage users in the background DO
 *
 * @author Taro path source code
 */
@TableName(value = "system_users", autoResultMap = true) // because SQL Server of system_user It's a keyword, so use system_users
@KeySequence("system_users_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 databaseofPrimary keySelf-increasing。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminUserDO extends TenantBaseDO {

    /**
     * userID
     */
    @TableId
    private Long id;
    /**
     * useraccount
     */
    private String username;
    /**
     * adddensebackofpassword
     *
     * Because it is currently used {@link BCryptPasswordEncoder} Encryptor, so you don't need to handle it yourself salt Salt
     */
    private String password;
    /**
     * userNick name
     */
    private String nickname;
    /**
     * Remark
     */
    private String remark;
    /**
     * department ID
     */
    private Long deptId;
    /**
     * Job number array
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Set<Long> postIds;
    /**
     * userMail
     */
    private String email;
    /**
     * phone number
     */
    private String mobile;
    /**
     * usersexDon't
     *
     * Enumeration class {@link SexEnum}
     */
    private Integer sex;
    /**
     * userheadpicture
     */
    private String avatar;
    /**
     * Account status
     *
     * enumerate {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * Last loginIP
     */
    private String loginIp;
    /**
     * Last logintime
     */
    private LocalDateTime loginDate;

}
