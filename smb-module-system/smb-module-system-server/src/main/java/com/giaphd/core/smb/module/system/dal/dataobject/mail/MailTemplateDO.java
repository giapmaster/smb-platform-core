package com.giaphd.core.smb.module.system.dal.dataobject.mail;

import java.util.List;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Email Template DO
 *
 * @author wangjingyi
 * @since 2022-03-21
 */
@TableName(value = "system_mail_template", autoResultMap = true)
@KeySequence("system_mail_template_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@TenantIgnore
public class MailTemplateDO extends BaseDO {

    /**
     * Primary key
     */
    private Long id;
    /**
     * Template name
     */
    private String name;
    /**
     * Template number
     */
    private String code;
    /**
     * The email account number sent
     *
     * Related {@link MailAccountDO#getId()}
     */
    private Long accountId;

    /**
     * Sender name
     */
    private String nickname;
    /**
     * title
     */
    private String title;
    /**
     * content
     */
    private String content;
    /**
     * Parameter array(automaticaccording tocontentgenerate)
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> params;
    /**
     * state
     *
     * enumerate {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * Remark
     */
    private String remark;

}
