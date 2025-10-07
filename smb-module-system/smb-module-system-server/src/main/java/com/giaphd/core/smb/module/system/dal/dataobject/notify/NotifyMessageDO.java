package com.giaphd.core.smb.module.system.dal.dataobject.notify;

import java.time.LocalDateTime;
import java.util.Map;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * Site message DO
 *
 * @author xrcoder
 */
@TableName(value = "system_notify_message", autoResultMap = true)
@KeySequence("system_notify_message_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotifyMessageDO extends BaseDO {

    /**
     * Site messageserial number，Self-increasing
     */
    @TableId
    private Long id;
    /**
     * User number
     *
     * Related MemberUserDO of id Fields、or AdminUserDO of id Fields
     */
    private Long userId;
    /**
     * User Type
     *
     * enumerate {@link UserTypeEnum}
     */
    private Integer userType;

    // ========= templateMutuallycloseFields =========

    /**
     * Template number
     *
     * Related {@link NotifyTemplateDO#getId()}
     */
    private Long templateId;
    /**
     * Template encoding
     *
     * Related {@link NotifyTemplateDO#getCode()}
     */
    private String templateCode;
    /**
     * Template type
     *
     * redundancy {@link NotifyTemplateDO#getType()}
     */
    private Integer templateType;
    /**
     * Template sender name
     *
     * redundancy {@link NotifyTemplateDO#getNickname()}
     */
    private String templateNickname;
    /**
     * Template content
     *
     * based on {@link NotifyTemplateDO#getContent()} Formatchangebackofcontent
     */
    private String templateContent;
    /**
     * Template parameters
     *
     * based on {@link NotifyTemplateDO#getParams()} loseenterbackofGinsengnumber
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Map<String, Object> templateParams;

    // ========= readPickMutuallycloseFields =========

    /**
     * Have you read it
     */
    private Boolean readStatus;
    /**
     * Reading time
     */
    private LocalDateTime readTime;

}
