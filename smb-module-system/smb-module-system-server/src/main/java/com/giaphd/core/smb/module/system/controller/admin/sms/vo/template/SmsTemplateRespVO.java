package com.giaphd.core.smb.module.system.controller.admin.sms.vo.template;

import java.time.LocalDateTime;
import java.util.List;

import com.giaphd.core.smb.framework.excel.core.annotations.DictFormat;
import com.giaphd.core.smb.framework.excel.core.convert.DictConvert;
import com.giaphd.core.smb.module.system.enums.DictTypeConstants;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Management backend - SMS template Response VO")
@Data
@ExcelIgnoreUnannotated
public class SmsTemplateRespVO {

    @Schema(description = "serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("serial number")
    private Long id;

    @Schema(description = "SMS type, see SmsTemplateTypeEnum Enumeration class", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "SMS signature", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.SMS_TEMPLATE_TYPE)
    private Integer type;

    @Schema(description = "On state, see CommonStatusEnum Enumeration class", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "Open status", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.COMMON_STATUS)
    private Integer status;

    @Schema(description = "Template encoding", requiredMode = Schema.RequiredMode.REQUIRED, example = "test_01")
    @ExcelProperty("Template encoding")
    private String code;

    @Schema(description = "Template name", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudao")
    @ExcelProperty("Template name")
    private String name;

    @Schema(description = "Template content", requiredMode = Schema.RequiredMode.REQUIRED, example = "Hello,{name}。You're too long{like}Now!")
    @ExcelProperty("Template content")
    private String content;

    @Schema(description = "Parameter array", example = "name,code")
    private List<String> params;

    @Schema(description = "Remark", example = "Hahaha")
    @ExcelProperty("Remark")
    private String remark;

    @Schema(description = "Short message API oftemplateserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "4383920")
    @ExcelProperty("Short message API oftemplateserial number")
    private String apiTemplateId;

    @Schema(description = "Short messagecanalroadserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    @ExcelProperty("Short messagecanalroadserial number")
    private Long channelId;

    @Schema(description = "Short messageChannel coding", requiredMode = Schema.RequiredMode.REQUIRED, example = "ALIYUN")
    @ExcelProperty(value = "Short messageChannel coding", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.SMS_CHANNEL_CODE)
    private String channelCode;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Creation time")
    private LocalDateTime createTime;

}
