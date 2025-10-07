package com.giaphd.core.smb.module.system.api.social.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "RPC Serve - Mini Program Subscription Message Template Response DTO")
@Data
public class SocialWxaSubscribeTemplateRespDTO {

    @Schema(description = "Template number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private String id;

    @Schema(description = "Template title", requiredMode = Schema.RequiredMode.REQUIRED, example = "Template title")
    private String title;

    @Schema(description = "Template content", requiredMode = Schema.RequiredMode.REQUIRED, example = "Template content")
    private String content;

    @Schema(description = "Template content example", requiredMode = Schema.RequiredMode.REQUIRED, example = "Template contentExample")
    private String example;

    @Schema(description = "Template type", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private Integer type; // 2: For a one-time subscription;3: For a long-term subscription

}
