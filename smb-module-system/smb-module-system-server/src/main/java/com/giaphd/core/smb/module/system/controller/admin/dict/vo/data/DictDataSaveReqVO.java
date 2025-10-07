package com.giaphd.core.smb.module.system.controller.admin.dict.vo.data;

import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.common.validation.InEnum;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Management backend - Dictionary data creation/Revise Request VO")
@Data
public class DictDataSaveReqVO {

    @Schema(description = "Dictionary data number", example = "1024")
    private Long id;

    @Schema(description = "Display order", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "Display orderCan't be empty")
    private Integer sort;

    @Schema(description = "Dictionary tags", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro tray")
    @NotBlank(message = "Dictionary tagsCan't be empty")
    @Size(max = 100, message = "Dictionary tagsThe length cannot exceed100Characters")
    private String label;

    @Schema(description = "Dictionary Value", requiredMode = Schema.RequiredMode.REQUIRED, example = "iocoder")
    @NotBlank(message = "Dictionary key value cannot be empty")
    @Size(max = 100, message = "Dictionary key-value length cannot exceed100Characters")
    private String value;

    @Schema(description = "Dictionary Type", requiredMode = Schema.RequiredMode.REQUIRED, example = "sys_common_sex")
    @NotBlank(message = "Dictionary TypeCan't be empty")
    @Size(max = 100, message = "Dictionary TypeThe length cannot exceed100Characters")
    private String dictType;

    @Schema(description = "state,See CommonStatusEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "stateCan't be empty")
    @InEnum(value = CommonStatusEnum.class, message = "RevisestateMust be {value}")
    private Integer status;

    @Schema(description = "Color Type,default、primary、success、info、warning、danger", example = "default")
    private String colorType;

    @Schema(description = "css style", example = "btn-visible")
    private String cssClass;

    @Schema(description = "Remark", example = "I'm a character")
    private String remark;

}
