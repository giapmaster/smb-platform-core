package com.giaphd.core.smb.module.system.controller.admin.auth.vo;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Management backend - Login user's menu information Response VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthMenuRespVO {

    @Schema(description = "Menu name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro tray")
    private Long id;

    @Schema(description = "Parent Menu ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long parentId;

    @Schema(description = "Menu name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro tray")
    private String name;

    @Schema(description = "Routing address,Only when the menu type is a menu or a directory, it is necessary to pass it.", example = "post")
    private String path;

    @Schema(description = "Component path,Only when the menu type is a menu, it is necessary to pass it.", example = "system/post/index")
    private String component;

    @Schema(description = "Component name", example = "SystemUser")
    private String componentName;

    @Schema(description = "Menu icon,Only when the menu type is a menu or a directory, it is necessary to pass it.", example = "/menu/list")
    private String icon;

    @Schema(description = "Is it visible", requiredMode = Schema.RequiredMode.REQUIRED, example = "false")
    private Boolean visible;

    @Schema(description = "Whether to cache", requiredMode = Schema.RequiredMode.REQUIRED, example = "false")
    private Boolean keepAlive;

    @Schema(description = "Whether it always displays", example = "false")
    private Boolean alwaysShow;

    /**
     * Subroutine
     */
    private List<AuthMenuRespVO> children;

}
