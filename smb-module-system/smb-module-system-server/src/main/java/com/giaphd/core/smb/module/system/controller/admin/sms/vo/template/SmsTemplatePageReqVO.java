package com.giaphd.core.smb.module.system.controller.admin.sms.vo.template;

import static com.giaphd.core.smb.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import com.giaphd.core.smb.framework.common.pojo.PageParam;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "Management backend - SMS template pagination Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SmsTemplatePageReqVO extends PageParam {

    @Schema(description = "SMS signature", example = "1")
    private Integer type;

    @Schema(description = "Open status", example = "1")
    private Integer status;

    @Schema(description = "Template encoding, fuzzy matching", example = "test_01")
    private String code;

    @Schema(description = "Template content, fuzzy matching", example = "Hello,{name}。You're too long{like}Now!")
    private String content;

    @Schema(description = "Short message API template number, fuzzy matching", example = "4383920")
    private String apiTemplateId;

    @Schema(description = "Short messageChannel number", example = "10")
    private Long channelId;

    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @Schema(description = "Creation time")
    private LocalDateTime[] createTime;

}
