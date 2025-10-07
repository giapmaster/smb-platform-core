package com.giaphd.core.smb.module.system.controller.admin.user.vo.user;

import com.giaphd.core.smb.framework.excel.core.annotations.DictFormat;
import com.giaphd.core.smb.framework.excel.core.convert.DictConvert;
import com.giaphd.core.smb.module.system.enums.DictTypeConstants;

import cn.idev.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * user Excel Import VO
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserImportExcelVO {

    @ExcelProperty("Login name")
    private String username;

    @ExcelProperty("username")
    private String nickname;

    @ExcelProperty("Department number")
    private Long deptId;

    @ExcelProperty("userMail")
    private String email;

    @ExcelProperty("phone number")
    private String mobile;

    @ExcelProperty(value = "usersexDon't", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.USER_SEX)
    private Integer sex;

    @ExcelProperty(value = "Account status", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.COMMON_STATUS)
    private Integer status;

}
