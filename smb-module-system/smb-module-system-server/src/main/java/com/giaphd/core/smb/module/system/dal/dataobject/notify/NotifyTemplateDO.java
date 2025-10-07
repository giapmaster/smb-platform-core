package com.giaphd.core.smb.module.system.dal.dataobject.notify;

import java.util.List;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * Site letter template DO
 *
 * @author xrcoder
 */
@TableName(value = "system_notify_template", autoResultMap = true)
@KeySequence("system_notify_template_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class NotifyTemplateDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Long id;
    /**
     * Template name
     */
    private String name;
    /**
     * Template encoding
     */
    private String code;
    /**
     * Template type
     *
     * correspond system_notify_template_type dictionary
     */
    private Integer type;
    /**
     * Sender name
     */
    private String nickname;
    /**
     * Template content
     */
    private String content;
    /**
     * Parameter array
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
