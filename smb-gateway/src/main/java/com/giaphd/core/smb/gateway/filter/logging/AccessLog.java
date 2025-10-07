package com.giaphd.core.smb.gateway.filter.logging;

import lombok.Data;
import org.springframework.cloud.gateway.route.Route;
import org.springframework.http.HttpStatus;
import org.springframework.util.MultiValueMap;

import java.time.LocalDateTime;

/**
 * Access log payload used by {@link AccessLogFilter}.
 */
@Data
public class AccessLog {

    /**
     * Tracing identifier forwarded downstream.
     */
    private String traceId;
    /**
     * Authenticated user identifier, if available.
     */
    private Long userId;
    /**
     * Indicates the type of the authenticated user.
     */
    private Integer userType;
    /**
     * Resolved gateway route (mapped to ApiAccessLogCreateReqDTO.applicationName).
     */
    private Route route;

    /**
     * HTTP scheme.
     */
    private String schema;
    /**
     * Request method.
     */
    private String requestMethod;
    /**
     * Full request URL.
     */
    private String requestUrl;
    /**
     * Query parameters from the request line.
     */
    private MultiValueMap<String, String> queryParams;
    /**
     * Request body (truncated upstream when necessary).
     */
    private String requestBody;
    /**
     * Request headers.
     */
    private MultiValueMap<String, String> requestHeaders;
    /**
     * Client IP address.
     */
    private String userIp;

    /**
     * Response body (mapped to ApiAccessLogCreateReqDTO result fields).
     */
    private String responseBody;
    /**
     * Response headers.
     */
    private MultiValueMap<String, String> responseHeaders;
    /**
     * HTTP status code of the response.
     */
    private HttpStatus httpStatus;

    /**
     * Request start time.
     */
    private LocalDateTime startTime;
    /**
     * Request end time.
     */
    private LocalDateTime endTime;
    /**
     * Total execution duration in milliseconds.
     */
    private Integer duration;

}

