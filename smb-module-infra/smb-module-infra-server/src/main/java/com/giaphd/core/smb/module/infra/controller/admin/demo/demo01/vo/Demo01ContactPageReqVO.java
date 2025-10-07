package com.giaphd.core.smb.module.infra.controller.admin.demo.demo01.vo;

import com.giaphd.core.smb.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.giaphd.core.smb.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "Management backend - Sample contact pagination Request VO")
@Data
public class Demo01ContactPageReqVO extends PageParam {

    @Schema(description = "name", example = "Zhang San")
    private String name;

    @Schema(description = "gender", example = "1")
    private Integer sex;

    @Schema(description = "Creation time")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}