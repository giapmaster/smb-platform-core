package com.giaphd.core.smb.module.system.controller.admin.permission.vo.menu;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Management backend - Menu information Response VO")
@Data
public class MenuRespVO {

    @Schema(description = "Menu number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "Menu name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro tray")
    @NotBlank(message = "Menu nameCan't be empty")
    @Size(max = 50, message = "Menu nameThe length cannot exceed50Characters")
    private String name;

    @Schema(description = "Permission ID,Only when the menu type is a button is passed", example = "sys:menu:add")
    @Size(max = 100)
    private String permission;

    @Schema(description = "Type, see MenuTypeEnum Enumeration class", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "Menu type cannot be empty")
    private Integer type;

    @Schema(description = "Display order", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "Display orderCan't be empty")
    private Integer sort;

    @Schema(description = "Parent Menu ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "Parent Menu ID Can't be empty")
    private Long parentId;

    @Schema(description = "Routing address,Only when the menu type is a menu or a directory, it is necessary to pass it.", example = "post")
    @Size(max = 200, message = "Routing addressCan't exceed200Characters")
    private String path;

    @Schema(description = "Menu icon,Only when the menu type is a menu or a directory, it is necessary to pass it.", example = "/menu/list")
    private String icon;

    @Schema(description = "Component path,Only when the menu type is a menu, it is necessary to pass it.", example = "system/post/index")
    @Size(max = 200, message = "Component pathCan't exceed255Characters")
    private String component;

    @Schema(description = "Component name", example = "SystemUser")
    private String componentName;

    @Schema(description = "state,See CommonStatusEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "stateCan't be empty")
    private Integer status;

    @Schema(description = "Is it OKSee", example = "false")
    private Boolean visible;

    @Schema(description = "Whether to cache", example = "false")
    private Boolean keepAlive;

    @Schema(description = "Whether it always displays", example = "false")
    private Boolean alwaysShow;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED, example = "Timestamp format")
    private LocalDateTime createTime;

}
