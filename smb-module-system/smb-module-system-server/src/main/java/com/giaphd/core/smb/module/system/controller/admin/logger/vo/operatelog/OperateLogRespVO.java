package com.giaphd.core.smb.module.system.controller.admin.logger.vo.operatelog;

import java.time.LocalDateTime;

import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import com.fhs.core.trans.vo.VO;
import com.giaphd.core.smb.module.system.dal.dataobject.user.AdminUserDO;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Schema(description = "Management backend - Operation log Response VO")
@Data
@ExcelIgnoreUnannotated
public class OperateLogRespVO implements VO {

    @Schema(description = "Log number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("Log number")
    private Long id;

    @Schema(description = "Link Tracking Number", requiredMode = Schema.RequiredMode.REQUIRED, example = "89aca178-a370-411c-ae02-3f0d672be4ab")
    private String traceId;

    @Schema(description = "User number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @Trans(type = TransType.SIMPLE, target = AdminUserDO.class, fields = "nickname", ref = "userName")
    private Long userId;
    @Schema(description = "User nickname", requiredMode = Schema.RequiredMode.REQUIRED, example = "taro")
    @ExcelProperty("Operator")
    private String userName;

    @Schema(description = "Operation module type", requiredMode = Schema.RequiredMode.REQUIRED, example = "Order")
    @ExcelProperty("Operation module type")
    private String type;

    @Schema(description = "Operation name", requiredMode = Schema.RequiredMode.REQUIRED, example = "createOrder")
    @ExcelProperty("Operation name")
    private String subType;

    @Schema(description = "Operation module business number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("Operation module business number")
    private Long bizId;

    @Schema(description = "Operation details", example = "Modify the number to 1 User information, change gender from male to female, change name from taro to source code。")
    private String action;

    @Schema(description = "Expand fields", example = "{'orderId': 1}")
    private String extra;

    @Schema(description = "Request method name", requiredMode = Schema.RequiredMode.REQUIRED, example = "GET")
    @NotEmpty(message = "Request method nameCan't be empty")
    private String requestMethod;

    @Schema(description = "Request address", requiredMode = Schema.RequiredMode.REQUIRED, example = "/xxx/yyy")
    private String requestUrl;

    @Schema(description = "user IP", requiredMode = Schema.RequiredMode.REQUIRED, example = "127.0.0.1")
    private String userIp;

    @Schema(description = "Browser UserAgent", requiredMode = Schema.RequiredMode.REQUIRED, example = "Mozilla/5.0")
    private String userAgent;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

}
