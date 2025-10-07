package com.giaphd.core.smb.module.system.dal.dataobject.sms;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Mobile phone verification code DO
 *
 * idx_mobile Index: Based on {@link #mobile} Fields
 *
 * @author Taro path source code
 */
@TableName("system_sms_code")
@KeySequence("system_sms_code_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class SmsCodeDO extends BaseDO {

    /**
     * serial number
     */
    private Long id;
    /**
     * Phone number
     */
    private String mobile;
    /**
     * Verification code
     */
    private String code;
    /**
     * Send scene
     *
     * enumerate {@link SmsCodeDO}
     */
    private Integer scene;
    /**
     * create IP
     */
    private String createIp;
    /**
     * Which one sent today
     */
    private Integer todayIndex;
    /**
     * Whether to use it
     */
    private Boolean used;
    /**
     * Use time
     */
    private LocalDateTime usedTime;
    /**
     * use IP
     */
    private String usedIp;

}
