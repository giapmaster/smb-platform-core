package com.giaphd.core.smb.module.system.api.dept.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * post Response DTO
 *
 * @author Taro path source code
 */
@Schema(description = "RPC Serve - post Response DTO")
@Data
public class PostRespDTO {

    @Schema(description = "postserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "postname", requiredMode = Schema.RequiredMode.REQUIRED, example = "Little potatoes")
    private String name;

    @Schema(description = "postcoding", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudao")
    private String code;

    @Schema(description = "postSort", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer sort;

    @Schema(description = "state", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer status; // See CommonStatusEnum enumerate

}
