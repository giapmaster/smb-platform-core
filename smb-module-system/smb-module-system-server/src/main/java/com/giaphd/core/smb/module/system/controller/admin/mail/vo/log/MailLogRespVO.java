package com.giaphd.core.smb.module.system.controller.admin.mail.vo.log;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Management backend - Email Log Response VO")
@Data
public class MailLogRespVO {

    @Schema(description = "serial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "31020")
    private Long id;

    @Schema(description = "userserial number", example = "30883")
    private Long userId;

    @Schema(description = "User type, see UserTypeEnum enumerate", example = "2")
    private Byte userType;

    @Schema(description = "Receive email address", requiredMode = Schema.RequiredMode.REQUIRED, example = "user1@example.com, user2@example.com")
    private List<String> toMails;

    @Schema(description = "Cc email address", requiredMode = Schema.RequiredMode.REQUIRED, example = "user3@example.com, user4@example.com")
    private List<String> ccMails;

    @Schema(description = "Secure email address", requiredMode = Schema.RequiredMode.REQUIRED, example = "user5@example.com, user6@example.com")
    private List<String> bccMails;

    @Schema(description = "Email accountserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "18107")
    private Long accountId;

    @Schema(description = "Send email address", requiredMode = Schema.RequiredMode.REQUIRED, example = "85757@qq.com")
    private String fromMail;

    @Schema(description = "templateserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "5678")
    private Long templateId;

    @Schema(description = "Template encoding", requiredMode = Schema.RequiredMode.REQUIRED, example = "test_01")
    private String templateCode;

    @Schema(description = "Template sender name", example = "Li Si")
    private String templateNickname;

    @Schema(description = "Email Title", requiredMode = Schema.RequiredMode.REQUIRED, example = "Test title")
    private String templateTitle;

    @Schema(description = "Email content", requiredMode = Schema.RequiredMode.REQUIRED, example = "Test content")
    private String templateContent;

    @Schema(description = "Mail parameters", requiredMode = Schema.RequiredMode.REQUIRED)
    private Map<String, Object> templateParams;

    @Schema(description = "Send status, see MailSendStatusEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Byte sendStatus;

    @Schema(description = "Send time")
    private LocalDateTime sendTime;

    @Schema(description = "Send the returned message ID", example = "28568")
    private String sendMessageId;

    @Schema(description = "Send exception")
    private String sendException;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

}
