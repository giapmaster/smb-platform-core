package com.giaphd.core.smb.module.system.controller.admin.mail.vo.template;

import static com.giaphd.core.smb.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import com.giaphd.core.smb.framework.common.pojo.PageParam;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "Management backend - Email template pagination Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MailTemplatePageReqVO extends PageParam {

    @Schema(description = "Status, see CommonStatusEnum enumerate", example = "1")
    private Integer status;

    @Schema(description = "Identification, fuzzy matching", example = "code_1024")
    private String code;

    @Schema(description = "Name, fuzzy match", example = "Taro")
    private String name;

    @Schema(description = "Account number", example = "2048")
    private Long accountId;

    @Schema(description = "Creation time")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
