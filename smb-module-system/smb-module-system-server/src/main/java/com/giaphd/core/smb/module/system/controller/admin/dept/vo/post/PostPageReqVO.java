package com.giaphd.core.smb.module.system.controller.admin.dept.vo.post;

import com.giaphd.core.smb.framework.common.pojo.PageParam;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "Management backend - Job pagination Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class PostPageReqVO extends PageParam {

    @Schema(description = "Job coding, fuzzy matching", example = "yudao")
    private String code;

    @Schema(description = "Job name, fuzzy matching", example = "Taro tray")
    private String name;

    @Schema(description = "Display status, see CommonStatusEnum Enumeration class", example = "1")
    private Integer status;

}
