package com.giaphd.core.smb.framework.common.biz.infra.logger.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * DTO used when creating API access logs.
 */
@Data
public class ApiAccessLogCreateReqDTO {

    /**
     * Distributed tracing identifier.
     */
    private String traceId;
    /**
     * Operator user id.
     */
    private Long userId;
    /**
     * Operator user type.
     */
    private Integer userType;
    /**
     * Application that produced the log entry.
     */
    @NotNull(message = "Application name cannot be null")
    private String applicationName;

    /**
     * HTTP method of the request.
     */
    @NotNull(message = "HTTP method cannot be null")
    private String requestMethod;
    /**
     * Requested URL.
     */
    @NotNull(message = "Request URL cannot be null")
    private String requestUrl;
    /**
     * Serialized request parameters.
     */
    private String requestParams;
    /**
     * Response body returned by the service.
     */
    private String responseBody;
    /**
     * Client IP address.
     */
    @NotNull(message = "IP address cannot be null")
    private String userIp;
    /**
     * Request User-Agent header value.
     */
    @NotNull(message = "User-Agent cannot be null")
    private String userAgent;

    /**
     * Business module classification.
     */
    private String operateModule;
    /**
     * Human readable operation name.
     */
    private String operateName;
    /**
     * Operation type code (see OperateTypeEnum).
     */
    private Integer operateType;

    /**
     * Request start time.
     */
    @NotNull(message = "Request start time cannot be null")
    private LocalDateTime beginTime;
    /**
     * Request end time.
     */
    @NotNull(message = "Request end time cannot be null")
    private LocalDateTime endTime;
    /**
     * Request execution duration in milliseconds.
     */
    @NotNull(message = "Duration cannot be null")
    private Integer duration;
    /**
     * Response status code.
     */
    @NotNull(message = "Result code cannot be null")
    private Integer resultCode;
    /**
     * Response message.
     */
    private String resultMsg;

}

