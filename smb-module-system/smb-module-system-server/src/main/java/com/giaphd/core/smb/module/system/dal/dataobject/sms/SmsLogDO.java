package com.giaphd.core.smb.module.system.dal.dataobject.sms;

import java.time.LocalDateTime;
import java.util.Map;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.giaphd.core.smb.module.system.enums.sms.SmsReceiveStatusEnum;
import com.giaphd.core.smb.module.system.enums.sms.SmsSendStatusEnum;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * SMS log DO
 *
 * @author zzf
 * @since 2021-01-25
 */
@TableName(value = "system_sms_log", autoResultMap = true)
@KeySequence("system_sms_log_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TenantIgnore
public class SmsLogDO extends BaseDO {

    /**
     * Self-added number
     */
    private Long id;

    // ========= Channel-related fields =========

    /**
     * SMS channel number
     *
     * Related {@link SmsChannelDO#getId()}
     */
    private Long channelId;
    /**
     * SMS channel coding
     *
     * redundancy {@link SmsChannelDO#getCode()}
     */
    private String channelCode;

    // ========= Template related fields =========

    /**
     * Template number
     *
     * Related {@link SmsTemplateDO#getId()}
     */
    private Long templateId;
    /**
     * Template encoding
     *
     * redundancy {@link SmsTemplateDO#getCode()}
     */
    private String templateCode;
    /**
     * SMS Type
     *
     * redundancy {@link SmsTemplateDO#getType()}
     */
    private Integer templateType;
    /**
     * based on {@link SmsTemplateDO#getContent()} Formatted content
     */
    private String templateContent;
    /**
     * based on {@link SmsTemplateDO#getParams()} Parameters after input
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Map<String, Object> templateParams;
    /**
     * Short message API ofTemplate number
     *
     * redundancy {@link SmsTemplateDO#getApiTemplateId()}
     */
    private String apiTemplateId;

    // ========= Mobile phone related fields =========

    /**
     * Phone number
     */
    private String mobile;
    /**
     * User number
     */
    private Long userId;
    /**
     * User Type
     *
     * enumerate {@link UserTypeEnum}
     */
    private Integer userType;

    // ========= Send related fields =========

    /**
     * Send status
     *
     * enumerate {@link SmsSendStatusEnum}
     */
    private Integer sendStatus;
    /**
     * Send time
     */
    private LocalDateTime sendTime;
    /**
     * Short message API Encoding of the send result
     *
     * Since the error code of a third party may be a string, use String type
     */
    private String apiSendCode;
    /**
     * Short message API Tip of failure to send
     */
    private String apiSendMsg;
    /**
     * Short message API Send the returned unique request ID
     *
     * ForandShort message API Positioning errors
     */
    private String apiRequestId;
    /**
     * Short message API Send the returned sequence number
     *
     * ForandShort message API flattowerofsendrememberrecordRelated
     */
    private String apiSerialNo;

    // ========= Receive related fields =========

    /**
     * Receive status
     *
     * enumerate {@link SmsReceiveStatusEnum}
     */
    private Integer receiveStatus;
    /**
     * Receive time
     */
    private LocalDateTime receiveTime;
    /**
     * Short message API The encoding of the received result
     */
    private String apiReceiveCode;
    /**
     * Short message API Reminder for receiving results
     */
    private String apiReceiveMsg;

}
