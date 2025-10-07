package com.giaphd.core.smb.module.system.controller.admin.mail.vo.log;

import static com.giaphd.core.smb.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import com.giaphd.core.smb.framework.common.pojo.PageParam;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "Management backend - Email Log Pagination Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MailLogPageReqVO extends PageParam {

    @Schema(description = "User number", example = "30883")
    private Long userId;

    @Schema(description = "User type, see UserTypeEnum enumerate", example = "2")
    private Integer userType;

    @Schema(description = "Receive email address, fuzzy matching", example = "76854@qq.com")
    private String toMail;

    @Schema(description = "Email account number", example = "18107")
    private Long accountId;

    @Schema(description = "Template number", example = "5678")
    private Long templateId;

    @Schema(description = "Send status, see MailSendStatusEnum enumerate", example = "1")
    private Integer sendStatus;

    @Schema(description = "Send time")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] sendTime;

}
