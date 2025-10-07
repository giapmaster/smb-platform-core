package com.giaphd.core.smb.module.infra.controller.admin.logger.vo.apierrorlog;

import com.giaphd.core.smb.framework.excel.core.annotations.DictFormat;
import com.giaphd.core.smb.framework.excel.core.convert.DictConvert;
import com.giaphd.core.smb.module.infra.enums.DictTypeConstants;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Management backend - API Error log Response VO")
@Data
@ExcelIgnoreUnannotated
public class ApiErrorLogRespVO {

    @Schema(description = "serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("serial number")
    private Long id;

    @Schema(description = "Link Trackingserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "66600cb6-7852-11eb-9439-0242ac130002")
    @ExcelProperty("Link Trackingserial number")
    private String traceId;

    @Schema(description = "userserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "666")
    @ExcelProperty("userserial number")
    private Long userId;

    @Schema(description = "User Type", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "User Type", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.USER_TYPE)
    private Integer userType;

    @Schema(description = "Application name", requiredMode = Schema.RequiredMode.REQUIRED, example = "dashboard")
    @ExcelProperty("Application name")
    private String applicationName;

    @Schema(description = "Request method name", requiredMode = Schema.RequiredMode.REQUIRED, example = "GET")
    @ExcelProperty("Request method name")
    private String requestMethod;

    @Schema(description = "Request address", requiredMode = Schema.RequiredMode.REQUIRED, example = "/xx/yy")
    @ExcelProperty("Request address")
    private String requestUrl;

    @Schema(description = "Request parameters", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Request parameters")
    private String requestParams;

    @Schema(description = "user IP", requiredMode = Schema.RequiredMode.REQUIRED, example = "127.0.0.1")
    @ExcelProperty("user IP")
    private String userIp;

    @Schema(description = "Browser UA", requiredMode = Schema.RequiredMode.REQUIRED, example = "Mozilla/5.0")
    @ExcelProperty("Browser UA")
    private String userAgent;

    @Schema(description = "Time of exception occurrence", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Time of exception occurrence")
    private LocalDateTime exceptionTime;

    @Schema(description = "Exception name", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Exception name")
    private String exceptionName;

    @Schema(description = "Message caused by exception", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Message caused by exception")
    private String exceptionMessage;

    @Schema(description = "Root message caused by exception", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Root message caused by exception")
    private String exceptionRootCauseMessage;

    @Schema(description = "Exception stack track", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Exception stack track")
    private String exceptionStackTrace;

    @Schema(description = "The full name of the class where the exception occurs", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("The full name of the class where the exception occurs")
    private String exceptionClassName;

    @Schema(description = "Class file where exception occurs", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Class file where exception occurs")
    private String exceptionFileName;

    @Schema(description = "The method name of the exception occurs", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("The method name of the exception occurs")
    private String exceptionMethodName;

    @Schema(description = "The row where the method of the exception occurs", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("The row where the method of the exception occurs")
    private Integer exceptionLineNumber;

    @Schema(description = "Processing status", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    @ExcelProperty(value = "Processing status", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.API_ERROR_LOG_PROCESS_STATUS)
    private Integer processStatus;

    @Schema(description = "Processing time", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Processing time")
    private LocalDateTime processTime;

    @Schema(description = "deal withuserserial number", example = "233")
    @ExcelProperty("deal withuserserial number")
    private Integer processUserId;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Creation time")
    private LocalDateTime createTime;

}
