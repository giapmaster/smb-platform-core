package com.giaphd.core.smb.framework.common.pojo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Schema(description = "Pagination parameters")
@Data
public class PageParam implements Serializable {

    private static final Integer PAGE_NO = 1;
    private static final Integer PAGE_SIZE = 10;

    /** Marker value indicating that pagination should be disabled. */
    public static final Integer PAGE_SIZE_NONE = -1;

    @Schema(description = "Current page number (starts from 1)", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "Page number cannot be null")
    @Min(value = 1, message = "Page number must be greater than or equal to 1")
    private Integer pageNo = PAGE_NO;

    @Schema(description = "Page size, maximum 100", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    @NotNull(message = "Page size cannot be null")
    @Min(value = 1, message = "Page size must be greater than or equal to 1")
    @Max(value = 100, message = "Page size must be less than or equal to 100")
    private Integer pageSize = PAGE_SIZE;

}

