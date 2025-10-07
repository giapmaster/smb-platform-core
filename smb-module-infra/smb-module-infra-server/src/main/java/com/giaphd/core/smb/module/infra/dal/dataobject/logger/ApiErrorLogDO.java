package com.giaphd.core.smb.module.infra.dal.dataobject.logger;

import com.giaphd.core.smb.framework.common.enums.UserTypeEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.module.infra.enums.logger.ApiErrorLogProcessStatusEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

/**
 * API Exception data
 *
 * @author Taro path source code
 */
@TableName("infra_api_error_log")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@KeySequence(value = "infra_api_error_log_seq")
public class ApiErrorLogDO extends BaseDO {

    /**
     * {@link #requestParams} Maximum length
     */
    public static final Integer REQUEST_PARAMS_MAX_LENGTH = 8000;

    /**
     * serial number
     */
    @TableId
    private Long id;
    /**
     * userserial number
     */
    private Long userId;
    /**
     * é“¾è·¯è¿½è¸ªserial number
     *
     * ä¸€èˆ¬æ¥è¯´ï¼Œé€šè¿‡é“¾è·¯è¿½è¸ªserial numberï¼Œå¯ä»¥å°†è®¿é—®æ—¥å¿—ï¼Œé”™è¯¯æ—¥å¿—ï¼Œé“¾è·¯è¿½è¸ªæ—¥å¿—ï¼Œlogger Print logs, etc., and combine them to make errorsã€‚
     */
    private String traceId;
    /**
     * User Type
     *
     * enumerate {@link UserTypeEnum}
     */
    private Integer userType;
    /**
     * Application name
     *
     * Currently read spring.application.name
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
     * user IP
     */
    private String userIp;
    /**
     * Browser UA
     */
    private String userAgent;

    // ========== Exception-related fields ==========

    /**
     * Time of exception occurrence
     */
    private LocalDateTime exceptionTime;
    /**
     * Exception name
     *
     * {@link Throwable#getClass()} The full name of the class
     */
    private String exceptionName;
    /**
     * Message caused by exception
     *
     * {@link cn.hutool.core.exceptions.ExceptionUtil#getMessage(Throwable)}
     */
    private String exceptionMessage;
    /**
     * Root message caused by exception
     *
     * {@link cn.hutool.core.exceptions.ExceptionUtil#getRootCauseMessage(Throwable)}
     */
    private String exceptionRootCauseMessage;
    /**
     * Exception stack track
     *
     * {@link org.apache.commons.lang3.exception.ExceptionUtils#getStackTrace(Throwable)}
     */
    private String exceptionStackTrace;
    /**
     * å¼‚å¸¸å‘ç”ŸThe full name of the class
     *
     * {@link StackTraceElement#getClassName()}
     */
    private String exceptionClassName;
    /**
     * Class file where exception occurs
     *
     * {@link StackTraceElement#getFileName()}
     */
    private String exceptionFileName;
    /**
     * The method name of the exception occurs
     *
     * {@link StackTraceElement#getMethodName()}
     */
    private String exceptionMethodName;
    /**
     * The row where the method of the exception occurs
     *
     * {@link StackTraceElement#getLineNumber()}
     */
    private Integer exceptionLineNumber;

    // ========== Process related fields ==========

    /**
     * Processing status
     *
     * enumerate {@link ApiErrorLogProcessStatusEnum}
     */
    private Integer processStatus;
    /**
     * Processing time
     */
    private LocalDateTime processTime;
    /**
     * å¤„ç†userserial number
     *
     * Related com.giaphd.core.smb.adminserver.modules.system.dal.dataobject.user.SysUserDO.SysUserDO#getId()
     */
    private Long processUserId;

}

