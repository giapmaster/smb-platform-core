package com.giaphd.core.smb.module.system.controller.admin.user.vo.profile;

import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.URL;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Schema(description = "Management backend - Update user personal information Request VO")
@Data
public class UserProfileUpdateReqVO {

    @Schema(description = "User nickname", example = "taro")
    @Size(max = 30, message = "User nicknameThe length cannot exceed 30 Characters")
    private String nickname;

    @Schema(description = "User email", example = "yudao@iocoder.cn")
    @Email(message = "The email format is incorrect")
    @Size(max = 50, message = "The email length cannot exceed 50 Characters")
    private String email;

    @Schema(description = "phone number", example = "15601691300")
    @Length(min = 11, max = 11, message = "The mobile phone number must be 11 Bit")
    private String mobile;

    @Schema(description = "User Gender, see SexEnum Enumeration class", example = "1")
    private Integer sex;

    @Schema(description = "Character avatar", example = "https://www.iocoder.cn/1.png")
    @URL(message = "The avatar address format is incorrect")
    private String avatar;

}
