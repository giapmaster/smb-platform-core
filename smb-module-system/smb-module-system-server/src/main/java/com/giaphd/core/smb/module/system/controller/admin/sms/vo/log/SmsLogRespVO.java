package com.giaphd.core.smb.module.system.controller.admin.sms.vo.log;

import java.time.LocalDateTime;
import java.util.Map;

import com.giaphd.core.smb.framework.excel.core.annotations.DictFormat;
import com.giaphd.core.smb.framework.excel.core.convert.DictConvert;
import com.giaphd.core.smb.framework.excel.core.convert.JsonConvert;
import com.giaphd.core.smb.module.system.enums.DictTypeConstants;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Management backend - SMS log Response VO")
@Data
@ExcelIgnoreUnannotated
public class SmsLogRespVO {

    @Schema(description = "serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("serial number")
    private Long id;

    @Schema(description = "Short messagecanalroadserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    @ExcelProperty("Short messagecanalroadserial number")
    private Long channelId;

    @Schema(description = "SMS channel coding", requiredMode = Schema.RequiredMode.REQUIRED, example = "ALIYUN")
    @ExcelProperty("SMS channel coding")
    private String channelCode;

    @Schema(description = "templateserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "20")
    @ExcelProperty("templateserial number")
    private Long templateId;

    @Schema(description = "Template encoding", requiredMode = Schema.RequiredMode.REQUIRED, example = "test-01")
    @ExcelProperty("Template encoding")
    private String templateCode;

    @Schema(description = "SMS Type", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "SMS Type", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.SMS_TEMPLATE_TYPE)
    private Integer templateType;

    @Schema(description = "SMS content", requiredMode = Schema.RequiredMode.REQUIRED, example = "Hello, your verification code is 1024")
    @ExcelProperty("SMS content")
    private String templateContent;

    @Schema(description = "SMS parameters", requiredMode = Schema.RequiredMode.REQUIRED, example = "name,code")
    @ExcelProperty(value = "SMS parameters", converter = JsonConvert.class)
    private Map<String, Object> templateParams;

    @Schema(description = "Short message API oftemplateserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "SMS_207945135")
    @ExcelProperty("Short message API oftemplateserial number")
    private String apiTemplateId;

    @Schema(description = "Phone number", requiredMode = Schema.RequiredMode.REQUIRED, example = "15601691300")
    @ExcelProperty("Phone number")
    private String mobile;

    @Schema(description = "userserial number", example = "10")
    @ExcelProperty("userserial number")
    private Long userId;

    @Schema(description = "User Type", example = "1")
    @ExcelProperty(value = "User Type", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.USER_TYPE)
    private Integer userType;

    @Schema(description = "Send status", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "Send status", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.SMS_SEND_STATUS)
    private Integer sendStatus;

    @Schema(description = "Send time")
    @ExcelProperty("Send time")
    private LocalDateTime sendTime;

    @Schema(description = "Short message API Encoding of the send result", example = "SUCCESS")
    @ExcelProperty("Short message API Encoding of the send result")
    private String apiSendCode;

    @Schema(description = "Short message API Tip of failure to send", example = "success")
    @ExcelProperty("Short message API Tip of failure to send")
    private String apiSendMsg;

    @Schema(description = "Short message API Send the returned unique request ID", example = "3837C6D3-B96F-428C-BBB2-86135D4B5B99")
    @ExcelProperty("Short message API Send the returned unique request ID")
    private String apiRequestId;

    @Schema(description = "Short message API Send the returned sequence number", example = "62923244790")
    @ExcelProperty("Short message API Send the returned sequence number")
    private String apiSerialNo;

    @Schema(description = "Receive status", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    @ExcelProperty(value = "Receive status", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.SMS_RECEIVE_STATUS)
    private Integer receiveStatus;

    @Schema(description = "Receive time")
    @ExcelProperty("Receive time")
    private LocalDateTime receiveTime;

    @Schema(description = "API The encoding of the received result", example = "DELIVRD")
    @ExcelProperty("API The encoding of the received result")
    private String apiReceiveCode;

    @Schema(description = "API Description of the received result", example = "usercatchreceivesuccess")
    @ExcelProperty("API Description of the received result")
    private String apiReceiveMsg;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Creation time")
    private LocalDateTime createTime;

}
