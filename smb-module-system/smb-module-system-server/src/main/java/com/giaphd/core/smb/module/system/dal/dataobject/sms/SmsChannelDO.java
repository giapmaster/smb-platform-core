package com.giaphd.core.smb.module.system.dal.dataobject.sms;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.giaphd.core.smb.module.system.framework.sms.core.enums.SmsChannelEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * SMS channel DO
 *
 * @author zzf
 * @since 2021-01-25
 */
@TableName(value = "system_sms_channel", autoResultMap = true)
@KeySequence("system_sms_channel_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@TenantIgnore
public class SmsChannelDO extends BaseDO {

    /**
     * Channel number
     */
    private Long id;
    /**
     * SMS signature
     */
    private String signature;
    /**
     * Channel coding
     *
     * enumerate {@link SmsChannelEnum}
     */
    private String code;
    /**
     * Enabled
     *
     * enumerate {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * Remark
     */
    private String remark;
    /**
     * Short message API Account
     */
    private String apiKey;
    /**
     * Short message API The key
     */
    private String apiSecret;
    /**
     * Short messagesendBackAdjust URL
     */
    private String callbackUrl;

}
