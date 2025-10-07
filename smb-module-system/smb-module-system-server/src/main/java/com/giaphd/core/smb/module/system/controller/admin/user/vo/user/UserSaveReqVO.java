package com.giaphd.core.smb.module.system.controller.admin.user.vo.user;

import java.util.Set;

import org.hibernate.validator.constraints.Length;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.giaphd.core.smb.framework.common.validation.Mobile;
import com.giaphd.core.smb.module.system.framework.operatelog.core.DeptParseFunction;
import com.giaphd.core.smb.module.system.framework.operatelog.core.PostParseFunction;
import com.giaphd.core.smb.module.system.framework.operatelog.core.SexParseFunction;
import com.mzt.logapi.starter.annotation.DiffLogField;

import cn.hutool.core.util.ObjectUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Management backend - User creation/Revise Request VO")
@Data
public class UserSaveReqVO {

    @Schema(description = "User number", example = "1024")
    private Long id;

    @Schema(description = "User account", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudao")
    @NotBlank(message = "User accountCan't be empty")
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "User accountDepend on number、letter composition")
    @Size(min = 4, max = 30, message = "User accountlengthfor 4-30 Characters")
    @DiffLogField(name = "User account")
    private String username;

    @Schema(description = "User nickname", requiredMode = Schema.RequiredMode.REQUIRED, example = "taro")
    @Size(max = 30, message = "User nicknameThe length cannot exceed30Characters")
    @DiffLogField(name = "User nickname")
    private String nickname;

    @Schema(description = "Remark", example = "I'm a user")
    @DiffLogField(name = "Remark")
    private String remark;

    @Schema(description = "Department number", example = "I'm a user")
    @DiffLogField(name = "department", function = DeptParseFunction.NAME)
    private Long deptId;

    @Schema(description = "Job number array", example = "1")
    @DiffLogField(name = "post", function = PostParseFunction.NAME)
    private Set<Long> postIds;

    @Schema(description = "User email", example = "yudao@iocoder.cn")
    @Email(message = "The email format is incorrect")
    @Size(max = 50, message = "The email length cannot exceed 50 Characters")
    @DiffLogField(name = "User email")
    private String email;

    @Schema(description = "phone number", example = "15601691300")
    @Mobile
    @DiffLogField(name = "phone number")
    private String mobile;

    @Schema(description = "User Gender, see SexEnum Enumeration class", example = "1")
    @DiffLogField(name = "User Gender", function = SexParseFunction.NAME)
    private Integer sex;

    @Schema(description = "User profile picture", example = "https://www.iocoder.cn/xxx.png")
    @DiffLogField(name = "User profile picture")
    private String avatar;

    // ========== only【create】When the fields to be passed ==========

    @Schema(description = "password", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    @Length(min = 4, max = 16, message = "passwordlengthfor 4-16 Bit")
    private String password;

    @AssertTrue(message = "passwordCan't be empty")
    @JsonIgnore
    public boolean isPasswordValid() {
        return id != null // Revisehour，No need for delivery
                || (ObjectUtil.isAllNotEmpty(password)); // When added, all must be passed password
    }

}
