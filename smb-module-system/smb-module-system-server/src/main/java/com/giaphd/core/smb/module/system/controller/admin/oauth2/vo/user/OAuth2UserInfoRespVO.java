package com.giaphd.core.smb.module.system.controller.admin.oauth2.vo.user;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Management backend - OAuth2 Obtain basic user information Response VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OAuth2UserInfoRespVO {

    @Schema(description = "User number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "User account", requiredMode = Schema.RequiredMode.REQUIRED, example = "taro")
    private String username;

    @Schema(description = "User nickname", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro tray")
    private String nickname;

    @Schema(description = "User email", example = "yudao@iocoder.cn")
    private String email;
    @Schema(description = "phone number", example = "15601691300")
    private String mobile;

    @Schema(description = "User Gender, see SexEnum Enumeration class", example = "1")
    private Integer sex;

    @Schema(description = "User profile picture", example = "https://www.iocoder.cn/xxx.png")
    private String avatar;

    /**
     * Department
     */
    private Dept dept;

    /**
     * Affiliated post array
     */
    private List<Post> posts;

    @Schema(description = "department")
    @Data
    public static class Dept {

        @Schema(description = "departmentserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
        private Long id;

        @Schema(description = "departmentname", requiredMode = Schema.RequiredMode.REQUIRED, example = "R&D Department")
        private String name;

    }

    @Schema(description = "post")
    @Data
    public static class Post {

        @Schema(description = "postserial number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
        private Long id;

        @Schema(description = "postname", requiredMode = Schema.RequiredMode.REQUIRED, example = "Development")
        private String name;

    }

}
