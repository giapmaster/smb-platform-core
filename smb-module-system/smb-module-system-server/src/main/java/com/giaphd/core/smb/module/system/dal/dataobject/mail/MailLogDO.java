package com.giaphd.core.smb.module.system.dal.dataobject.mail;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.mybatis.core.type.StringListTypeHandler;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.giaphd.core.smb.module.system.enums.mail.MailSendStatusEnum;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * Email Log DO
 * Record each email sending
 *
 * @author wangjingyi
 * @since 2022-03-21
 */
@TableName(value = "system_mail_log", autoResultMap = true)
@KeySequence("system_mail_log_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TenantIgnore
public class MailLogDO extends BaseDO implements Serializable {

    /**
     * Log number, self-increase
     */
    private Long id;

    /**
     * User code
     */
    private Long userId;
    /**
     * User Type
     *
     * enumerate {@link UserTypeEnum}
     */
    private Integer userType;

    /**
     * Receive email address
     */
    @TableField(typeHandler = StringListTypeHandler.class)
    private List<String> toMails;
    /**
     * Receive email address
     */
    @TableField(typeHandler = StringListTypeHandler.class)
    private List<String> ccMails;
    /**
     * Secure email address
     */
    @TableField(typeHandler = StringListTypeHandler.class)
    private List<String> bccMails;

    /**
     * Email account number
     *
     * Related {@link MailAccountDO#getId()}
     */
    private Long accountId;
    /**
     * Send email address
     *
     * redundancy {@link MailAccountDO#getMail()}
     */
    private String fromMail;

    // ========= Template related fields =========
    /**
     * Template number
     *
     * Related {@link MailTemplateDO#getId()}
     */
    private Long templateId;
    /**
     * Template encoding
     *
     * redundancy {@link MailTemplateDO#getCode()}
     */
    private String templateCode;
    /**
     * Template sender name
     *
     * redundancy {@link MailTemplateDO#getNickname()}
     */
    private String templateNickname;
    /**
     * Template title
     */
    private String templateTitle;
    /**
     * Template content
     *
     * based on {@link MailTemplateDO#getContent()} Formatted content
     */
    private String templateContent;
    /**
     * Template parameters
     *
     * based on {@link MailTemplateDO#getParams()} Parameters after input
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Map<String, Object> templateParams;

    // ========= Send related fields =========
    /**
     * Send status
     *
     * enumerate {@link MailSendStatusEnum}
     */
    private Integer sendStatus;
    /**
     * Send time
     */
    private LocalDateTime sendTime;
    /**
     * Send the returned message ID
     */
    private String sendMessageId;
    /**
     * Send exception
     */
    private String sendException;

}
