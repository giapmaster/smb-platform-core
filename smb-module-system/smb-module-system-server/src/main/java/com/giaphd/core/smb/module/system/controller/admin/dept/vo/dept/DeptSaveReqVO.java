package com.giaphd.core.smb.module.system.controller.admin.dept.vo.dept;

import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.common.validation.InEnum;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Management backend - Department creation/Revise Request VO")
@Data
public class DeptSaveReqVO {

    @Schema(description = "Department number", example = "1024")
    private Long id;

    @Schema(description = "Department name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro tray")
    @NotBlank(message = "Department nameCan't be empty")
    @Size(max = 30, message = "Department nameThe length cannot exceed 30 Characters")
    private String name;

    @Schema(description = "Parent department ID", example = "1024")
    private Long parentId;

    @Schema(description = "Display order", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "Display orderCan't be empty")
    private Integer sort;

    @Schema(description = "User number of person in charge", example = "2048")
    private Long leaderUserId;

    @Schema(description = "Contact number", example = "15601691000")
    @Size(max = 11, message = "Contact numberThe length cannot exceed11Characters")
    private String phone;

    @Schema(description = "Mail", example = "yudao@iocoder.cn")
    @Email(message = "MailIncorrect format")
    @Size(max = 50, message = "MailThe length cannot exceed 50 Characters")
    private String email;

    @Schema(description = "state,See CommonStatusEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "stateCan't be empty")
    @InEnum(value = CommonStatusEnum.class, message = "RevisestateMust be {value}")
    private Integer status;

}
