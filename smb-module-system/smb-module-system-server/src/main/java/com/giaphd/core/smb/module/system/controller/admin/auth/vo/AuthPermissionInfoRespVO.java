package com.giaphd.core.smb.module.system.controller.admin.auth.vo;

import java.util.List;
import java.util.Set;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Management backend - Login user permission information Response VO, additionally including user information and role list")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthPermissionInfoRespVO {

    @Schema(description = "User Information", requiredMode = Schema.RequiredMode.REQUIRED)
    private UserVO user;

    @Schema(description = "Role Identification Array", requiredMode = Schema.RequiredMode.REQUIRED)
    private Set<String> roles;

    @Schema(description = "Operation permission array", requiredMode = Schema.RequiredMode.REQUIRED)
    private Set<String> permissions;

    @Schema(description = "Menu Tree", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<MenuVO> menus;

    @Schema(description = "User Information VO")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UserVO {

        @Schema(description = "User number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
        private Long id;

        @Schema(description = "User nickname", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro path source code")
        private String nickname;

        @Schema(description = "User profile picture", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn/xx.jpg")
        private String avatar;

        @Schema(description = "Department number", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
        private Long deptId;

        @Schema(description = "User account", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudao")
        private String username;

        @Schema(description = "User email", example = "yudao@iocoder.cn")
        private String email;

    }

    @Schema(description = "Management backend - Login user's menu information Response VO")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MenuVO {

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
        private List<MenuVO> children;

    }

}
