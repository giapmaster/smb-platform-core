package com.giaphd.core.smb.framework.common.biz.system.logger.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(name = "RPC – Operation log create request DTO")
@Data
public class OperateLogCreateReqDTO {

    @Schema(description = "Distributed tracing identifier", requiredMode = Schema.RequiredMode.REQUIRED, example = "89aca178-a370-411c-ae02-3f0d672be4ab")
    private String traceId;

    @Schema(description = "Operator user id", requiredMode = Schema.RequiredMode.REQUIRED, example = "666")
    @NotNull(message = "User id cannot be null")
    private Long userId;
    @Schema(description = "Operator user type (see UserTypeEnum)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "User type cannot be null")
    private Integer userType;
    @Schema(description = "Operation category", requiredMode = Schema.RequiredMode.REQUIRED, example = "Order")
    @NotEmpty(message = "Type cannot be empty")
    private String type;
    @Schema(description = "Operation sub category", requiredMode = Schema.RequiredMode.REQUIRED, example = "Order detail")
    @NotEmpty(message = "Sub type cannot be empty")
    private String subType;
    @Schema(description = "Related business id", requiredMode = Schema.RequiredMode.REQUIRED, example = "188")
    @NotNull(message = "Business id cannot be null")
    private Long bizId;
    @Schema(description = "Operation description", requiredMode = Schema.RequiredMode.REQUIRED,
            example = "Order module – update order status")
    @NotEmpty(message = "Action cannot be empty")
    private String action;
    @Schema(description = "Additional information", example = "{\"orderId\": \"1\"}")
    private String extra;

    @Schema(description = "HTTP method", requiredMode = Schema.RequiredMode.REQUIRED, example = "GET")
    @NotEmpty(message = "HTTP method cannot be empty")
    private String requestMethod;
    @Schema(description = "Requested URL", requiredMode = Schema.RequiredMode.REQUIRED, example = "/order/get")
    @NotEmpty(message = "Request URL cannot be empty")
    private String requestUrl;
    @Schema(description = "Client IP", requiredMode = Schema.RequiredMode.REQUIRED, example = "127.0.0.1")
    @NotEmpty(message = "User IP cannot be empty")
    private String userIp;
    @Schema(description = "User-Agent header", requiredMode = Schema.RequiredMode.REQUIRED, example = "Mozilla/5.0")
    @NotEmpty(message = "User-Agent cannot be empty")
    private String userAgent;

}

