package com.giaphd.core.smb.module.system.controller.admin.user.vo.profile;

import java.time.LocalDateTime;
import java.util.List;

import com.giaphd.core.smb.module.system.controller.admin.dept.vo.dept.DeptSimpleRespVO;
import com.giaphd.core.smb.module.system.controller.admin.dept.vo.post.PostSimpleRespVO;
import com.giaphd.core.smb.module.system.controller.admin.permission.vo.role.RoleSimpleRespVO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Management backend - User personal center information Response VO")
public class UserProfileRespVO {

    @Schema(description = "User number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "User account", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudao")
    private String username;

    @Schema(description = "User nickname", requiredMode = Schema.RequiredMode.REQUIRED, example = "taro")
    private String nickname;

    @Schema(description = "User email", example = "yudao@iocoder.cn")
    private String email;

    @Schema(description = "phone number", example = "15601691300")
    private String mobile;

    @Schema(description = "User Gender, see SexEnum Enumeration class", example = "1")
    private Integer sex;

    @Schema(description = "User profile picture", example = "https://www.iocoder.cn/xxx.png")
    private String avatar;

    @Schema(description = "Last login IP", requiredMode = Schema.RequiredMode.REQUIRED, example = "192.168.1.1")
    private String loginIp;

    @Schema(description = "Last logintime", requiredMode = Schema.RequiredMode.REQUIRED, example = "Timestamp format")
    private LocalDateTime loginDate;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED, example = "Timestamp format")
    private LocalDateTime createTime;

    /**
     * Role
     */
    private List<RoleSimpleRespVO> roles;
    /**
     * Department
     */
    private DeptSimpleRespVO dept;
    /**
     * Affiliated post array
     */
    private List<PostSimpleRespVO> posts;

}
