package com.giaphd.core.smb.module.system.controller.admin.user.vo.user;

import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.common.validation.InEnum;
import com.giaphd.core.smb.framework.dict.validation.InDict;
import com.giaphd.core.smb.module.system.enums.DictTypeConstants;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Management backend - User update status Request VO")
@Data
public class UserUpdateStatusReqVO {

    @Schema(description = "User number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "The role number cannot be empty")
    private Long id;

    @Schema(description = "Status, see CommonStatusEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "The status cannot be empty")
    @InEnum(value = CommonStatusEnum.class, message = "The modification status must be {value}")
    @InDict(type = DictTypeConstants.COMMON_STATUS)
    private Integer status;

}
