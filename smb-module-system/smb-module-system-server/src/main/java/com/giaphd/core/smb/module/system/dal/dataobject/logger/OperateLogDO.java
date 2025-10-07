package com.giaphd.core.smb.module.system.dal.dataobject.logger;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;

import lombok.Data;

/**
 * Operation log table
 *
 * @author Taro path source code
 */
@TableName(value = "system_operate_log", autoResultMap = true)
@KeySequence("system_operate_log_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
public class OperateLogDO extends BaseDO {

    /**
     * Log primary key
     */
    @TableId
    private Long id;
    /**
     * Link Tracking Number
     *
     * Generally speaking，passLink Tracking Number，Access logs can be transferred，Error log，Link Tracking Log，logger Print logs, etc., and combine them to make errors。
     */
    private String traceId;
    /**
     * User number
     *
     * Related MemberUserDO of id Attribute, or AdminUserDO of id property
     */
    private Long userId;
    /**
     * User Type
     *
     * Related {@link  UserTypeEnum}
     */
    private Integer userType;
    /**
     * Operation module type
     */
    private String type;
    /**
     * Operation name
     */
    private String subType;
    /**
     * Operation module business number
     */
    private Long bizId;
    /**
     * Log content，rememberrecordallindivualoperateofbrightthin
     *
     * For example, modify the number as 1 ofuserinformation，Change gender from male to female，Change the name from taro to source code。
     */
    private String action;
    /**
     * Expand fields，havesomecomplexmiscellaneousofIndustryService，Some fields need to be recorded ( JSON Format )
     *
     * For example, record the order number,{ orderId: "1"}
     */
    private String extra;

    /**
     * Request method name
     */
    private String requestMethod;
    /**
     * Request address
     */
    private String requestUrl;
    /**
     * user IP
     */
    private String userIp;
    /**
     * Browser UA
     */
    private String userAgent;

}
