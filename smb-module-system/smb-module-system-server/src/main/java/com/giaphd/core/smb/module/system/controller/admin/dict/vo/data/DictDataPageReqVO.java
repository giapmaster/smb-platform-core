package com.giaphd.core.smb.module.system.controller.admin.dict.vo.data;

import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.common.pojo.PageParam;
import com.giaphd.core.smb.framework.common.validation.InEnum;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "Management backend - Dictionary Type Pagination List Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class DictDataPageReqVO extends PageParam {

    @Schema(description = "Dictionary tags", example = "Taro tray")
    @Size(max = 100, message = "Dictionary tagsThe length cannot exceed100Characters")
    private String label;

    @Schema(description = "Dictionary type, fuzzy matching", example = "sys_common_sex")
    @Size(max = 100, message = "The dictionary type type length cannot exceed100Characters")
    private String dictType;

    @Schema(description = "Display status, see CommonStatusEnum Enumeration class", example = "1")
    @InEnum(value = CommonStatusEnum.class, message = "The modification status must be {value}")
    private Integer status;

}
