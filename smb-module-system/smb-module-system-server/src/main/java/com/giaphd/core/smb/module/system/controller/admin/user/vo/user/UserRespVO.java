package com.giaphd.core.smb.module.system.controller.admin.user.vo.user;

import java.time.LocalDateTime;
import java.util.Set;

import com.giaphd.core.smb.framework.excel.core.annotations.DictFormat;
import com.giaphd.core.smb.framework.excel.core.convert.DictConvert;
import com.giaphd.core.smb.module.system.enums.DictTypeConstants;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Management backend - User Information Response VO")
@Data
@ExcelIgnoreUnannotated
public class UserRespVO{

    @Schema(description = "User number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("User number")
    private Long id;

    @Schema(description = "User account", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudao")
    @ExcelProperty("Username")
    private String username;

    @Schema(description = "User nickname", requiredMode = Schema.RequiredMode.REQUIRED, example = "taro")
    @ExcelProperty("User nickname")
    private String nickname;

    @Schema(description = "Remark", example = "I'm a user")
    private String remark;

    @Schema(description = "departmentID", example = "I'm a user")
    private Long deptId;
    @Schema(description = "departmentname", example = "IT department")
    @ExcelProperty("departmentname")
    private String deptName;

    @Schema(description = "Job number array", example = "1")
    private Set<Long> postIds;

    @Schema(description = "User email", example = "yudao@iocoder.cn")
    @ExcelProperty("User email")
    private String email;

    @Schema(description = "phone number", example = "15601691300")
    @ExcelProperty("phone number")
    private String mobile;

    @Schema(description = "User Gender, see SexEnum Enumeration class", example = "1")
    @ExcelProperty(value = "User Gender", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.USER_SEX)
    private Integer sex;

    @Schema(description = "User profile picture", example = "https://www.iocoder.cn/xxx.png")
    private String avatar;

    @Schema(description = "Status, see CommonStatusEnum Enumeration class", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "Account status", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.COMMON_STATUS)
    private Integer status;

    @Schema(description = "Last login IP", requiredMode = Schema.RequiredMode.REQUIRED, example = "192.168.1.1")
    @ExcelProperty("Last loginIP")
    private String loginIp;

    @Schema(description = "Last logintime", requiredMode = Schema.RequiredMode.REQUIRED, example = "Timestamp format")
    @ExcelProperty("Last logintime")
    private LocalDateTime loginDate;

    @Schema(description = "Creation time", requiredMode = Schema.RequiredMode.REQUIRED, example = "Timestamp format")
    private LocalDateTime createTime;

}
