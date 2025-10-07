package com.giaphd.core.smb.module.system.controller.admin.permission.vo.menu;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Management backend - Menu List Request VO")
@Data
public class MenuListReqVO {

    @Schema(description = "Menu name, fuzzy match", example = "Taro tray")
    private String name;

    @Schema(description = "Display status, see CommonStatusEnum Enumeration class", example = "1")
    private Integer status;

}
