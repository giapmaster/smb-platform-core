package com.giaphd.core.smb.module.system.controller.admin.notice.vo;

import com.giaphd.core.smb.framework.common.pojo.PageParam;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "Management backend - Notices and Announcements Pagination Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class NoticePageReqVO extends PageParam {

    @Schema(description = "Notification announcement name, fuzzy match", example = "Taro tray")
    private String title;

    @Schema(description = "Display status, see CommonStatusEnum Enumeration class", example = "1")
    private Integer status;

}
