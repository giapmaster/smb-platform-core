package com.giaphd.core.smb.module.infra.dal.dataobject.logger;

import com.giaphd.core.smb.framework.apilog.core.enums.OperateTypeEnum;
import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

/**
 * API Access log
 *
 * @author Taro path source code
 */
@TableName("infra_api_access_log")
@KeySequence(value = "infra_api_access_log_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiAccessLogDO extends BaseDO {

    /**
     * {@link #requestParams} Maximum length
     */
    public static final Integer REQUEST_PARAMS_MAX_LENGTH = 8000;

    /**
     * {@link #resultMsg} Maximum length
     */
    public static final Integer RESULT_MSG_MAX_LENGTH = 512;

    /**
     * serial number
     */
    @TableId
    private Long id;
    /**
     * é“¾è·¯è¿½è¸ªserial number
     *
     * ä¸€èˆ¬æ¥è¯´ï¼Œé€šè¿‡é“¾è·¯è¿½è¸ªserial numberï¼Œå¯ä»¥å°†Access logï¼Œé”™è¯¯æ—¥å¿—ï¼Œé“¾è·¯è¿½è¸ªæ—¥å¿—ï¼Œlogger Print logs, etc., and combine them to make errorsã€‚
     */
    private String traceId;
    /**
     * userserial number
     */
    private Long userId;
    /**
     * User Type
     *
     * enumerate {@link UserTypeEnum}
     */
    private Integer userType;
    /**
     * Application name
     *
     * Currently read `spring.application.name` Configuration Items
     */
    private String applicationName;

    // ========== Request related fields ==========

    /**
     * Request method name
     */
    private String requestMethod;
    /**
     * Access address
     */
    private String requestUrl;
    /**
     * Request parameters
     *
     * query: Query String
     * body: Quest Body
     */
    private String requestParams;
    /**
     * Response results
     */
    private String responseBody;
    /**
     * user IP
     */
    private String userIp;
    /**
     * Browser UA
     */
    private String userAgent;

    // ========== Execute related fields ==========

    /**
     * Operation module
     */
    private String operateModule;
    /**
     * Operation name
     */
    private String operateName;
    /**
     * Operation classification
     *
     * enumerate {@link OperateTypeEnum}
     */
    private Integer operateType;

    /**
     * Start request time
     */
    private LocalDateTime beginTime;
    /**
     * End request time
     */
    private LocalDateTime endTime;
    /**
     * Execution time, unit: milliseconds
     */
    private Integer duration;

    /**
     * Result code
     *
     * Currently used {@link CommonResult#getCode()} property
     */
    private Integer resultCode;
    /**
     * Results Tips
     *
     * Currently used {@link CommonResult#getMsg()} property
     */
    private String resultMsg;

}

