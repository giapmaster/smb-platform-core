package com.giaphd.core.smb.framework.common.biz.infra.logger.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "RPC – API error log creation request")
@Data
public class ApiErrorLogCreateReqDTO {

    @Schema(description = "Distributed tracing identifier", example = "89aca178-a370-411c-ae02-3f0d672be4ab")
    private String traceId;

    @Schema(description = "Operator user id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long userId;
    @Schema(description = "Operator user type", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer userType;
    @Schema(description = "Application that produced the request", requiredMode = Schema.RequiredMode.REQUIRED, example = "system-server")
    @NotNull(message = "Application name cannot be null")
    private String applicationName;

    @Schema(description = "HTTP method", requiredMode = Schema.RequiredMode.REQUIRED, example = "GET")
    @NotNull(message = "HTTP method cannot be null")
    private String requestMethod;
    @Schema(description = "Requested URL", requiredMode = Schema.RequiredMode.REQUIRED, example = "/xxx/yyy")
    @NotNull(message = "Request URL cannot be null")
    private String requestUrl;
    @Schema(description = "Serialized request parameters", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Request parameters cannot be null")
    private String requestParams;
    @Schema(description = "Client IP address", requiredMode = Schema.RequiredMode.REQUIRED, example = "127.0.0.1")
    @NotNull(message = "IP address cannot be null")
    private String userIp;
    @Schema(description = "User-Agent header", requiredMode = Schema.RequiredMode.REQUIRED, example = "Mozilla/5.0")
    @NotNull(message = "User-Agent cannot be null")
    private String userAgent;

    @Schema(description = "Exception occurrence time", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Exception time cannot be null")
    private LocalDateTime exceptionTime;
    @Schema(description = "Exception name", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Exception name cannot be null")
    private String exceptionName;
    @Schema(description = "Exception class name", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Exception class name cannot be null")
    private String exceptionClassName;
    @Schema(description = "Source file", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Exception file name cannot be null")
    private String exceptionFileName;
    @Schema(description = "Source method", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Exception method name cannot be null")
    private String exceptionMethodName;
    @Schema(description = "Source line number", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Exception line number cannot be null")
    private Integer exceptionLineNumber;
    @Schema(description = "Stack trace", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Exception stack trace cannot be null")
    private String exceptionStackTrace;
    @Schema(description = "Root cause message", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Exception root cause message cannot be null")
    private String exceptionRootCauseMessage;
    @Schema(description = "Exception message", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Exception message cannot be null")
    private String exceptionMessage;

}

