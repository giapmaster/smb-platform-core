package com.giaphd.core.smb.module.system.api.logger.dto;

import java.time.LocalDateTime;

import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import com.fhs.core.trans.vo.VO;
import com.giaphd.core.smb.module.system.api.user.AdminUserApi;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(name = "RPC Serve - System operation log Response DTO")
@Data
public class OperateLogRespDTO implements VO {

    @Schema(description = "Log number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "Link Tracking Number", requiredMode = Schema.RequiredMode.REQUIRED, example = "89aca178-a370-411c-ae02-3f0d672be4ab")
    private String traceId;
    @Schema(description = "User number", requiredMode = Schema.RequiredMode.REQUIRED, example = "666")
    @Trans(type = TransType.AUTO_TRANS, key = AdminUserApi.PREFIX, fields = "nickname", ref = "userName")
    private Long userId;
    @Schema(description = "Username", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro tray")
    private String userName;
    @Schema(description = "User type, see UserTypeEnum enumerate", requiredMode = Schema.RequiredMode.REQUIRED, example = "2" )
    private Integer userType;
    @Schema(description = "Operation module type", requiredMode = Schema.RequiredMode.REQUIRED, example = "Order")
    private String type;
    @Schema(description = "Operation name", requiredMode = Schema.RequiredMode.REQUIRED, example = "createOrder")
    private String subType;
    @Schema(description = "Operation module business number", requiredMode = Schema.RequiredMode.REQUIRED, example = "188")
    private Long bizId;
    @Schema(description = "Operation content", requiredMode = Schema.RequiredMode.REQUIRED,
            example = "Modify the number to 1 ofuserMessage: Change gender from male to female, change name fromTaro trayChange to source code")
    private String action;
    @Schema(description = "Expand fields", example = "{\"orderId\": \"1\"}")
    private String extra;

    @Schema(description = "Request method name", requiredMode = Schema.RequiredMode.REQUIRED, example = "GET")
    private String requestMethod;
    @Schema(description = "Request address", requiredMode = Schema.RequiredMode.REQUIRED, example = "/order/get")
    private String requestUrl;
    @Schema(description = "user IP", requiredMode = Schema.RequiredMode.REQUIRED, example = "127.0.0.1")
    private String userIp;
    @Schema(description = "Browser UserAgent", requiredMode = Schema.RequiredMode.REQUIRED, example = "Mozilla/5.0")
    private String userAgent;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

}
