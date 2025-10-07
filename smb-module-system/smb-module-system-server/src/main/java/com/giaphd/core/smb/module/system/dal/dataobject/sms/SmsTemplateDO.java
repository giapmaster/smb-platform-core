package com.giaphd.core.smb.module.system.dal.dataobject.sms;

import java.util.List;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.giaphd.core.smb.module.system.enums.sms.SmsTemplateTypeEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * SMS template DO
 *
 * @author zzf
 * @since 2021-01-25
 */
@TableName(value = "system_sms_template", autoResultMap = true)
@KeySequence("system_sms_template_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@TenantIgnore
public class SmsTemplateDO extends BaseDO {

    /**
     * Self-added number
     */
    private Long id;

    // ========= Template related fields =========

    /**
     * SMS Type
     *
     * enumerate {@link SmsTemplateTypeEnum}
     */
    private Integer type;
    /**
     * Enabled
     *
     * enumerate {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * Template encoding, guaranteed to be unique
     */
    private String code;
    /**
     * Template name
     */
    private String name;
    /**
     * Template content
     *
     * Content parameters, use {} Including, for example {name}
     */
    private String content;
    /**
     * Parameter array(Automatically generate based on content)
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> params;
    /**
     * Remark
     */
    private String remark;
    /**
     * Short message API Template number
     */
    private String apiTemplateId;

    // ========= Channel-related fields =========

    /**
     * Short messageChannel number
     *
     * Related {@link SmsChannelDO#getId()}
     */
    private Long channelId;
    /**
     * Short messageChannel coding
     *
     * redundancy {@link SmsChannelDO#getCode()}
     */
    private String channelCode;

}
