package com.giaphd.core.smb.module.system.dal.dataobject.mail;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Email account DO
 *
 * Purpose: Configure the account to send the email address
 *
 * @author wangjingyi
 * @since 2022-03-21
 */
@TableName(value = "system_mail_account", autoResultMap = true)
@KeySequence("system_mail_account_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@TenantIgnore
public class MailAccountDO extends BaseDO {

    /**
     * Primary key
     */
    @TableId
    private Long id;
    /**
     * Mail
     */
    private String mail;

    /**
     * username
     */
    private String username;
    /**
     * password
     */
    private String password;
    /**
     * SMTP Server domain name
     */
    private String host;
    /**
     * SMTP Server Port
     */
    private Integer port;
    /**
     * Whether to enable SSL
     */
    private Boolean sslEnable;
    /**
     * Whether to enable STARTTLS
     */
    private Boolean starttlsEnable;

}
