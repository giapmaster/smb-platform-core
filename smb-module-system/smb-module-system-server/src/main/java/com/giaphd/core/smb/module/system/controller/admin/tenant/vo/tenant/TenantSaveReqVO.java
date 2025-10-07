package com.giaphd.core.smb.module.system.controller.admin.tenant.vo.tenant;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.validator.constraints.Length;

import com.fasterxml.jackson.annotation.JsonIgnore;

import cn.hutool.core.util.ObjectUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Management backend - Tenant creation/Revise Request VO")
@Data
public class TenantSaveReqVO {

    @Schema(description = "Tenant number", example = "1024")
    private Long id;

    @Schema(description = "Tenant name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Taro tray")
    @NotNull(message = "Tenant nameCan't be empty")
    private String name;

    @Schema(description = "Contact", requiredMode = Schema.RequiredMode.REQUIRED, example = "taro")
    @NotNull(message = "ContactCan't be empty")
    private String contactName;

    @Schema(description = "Contact your phone", example = "15601691300")
    private String contactMobile;

    @Schema(description = "Tenant status", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "Tenant status")
    private Integer status;

    @Schema(description = "Bind the domain name array", example = "https://www.iocoder.cn")
    private List<String> websites;

    @Schema(description = "Tenant package number", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "Tenant package numberCan't be empty")
    private Long packageId;

    @Schema(description = "Expiration time", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Expiration timeCan't be empty")
    private LocalDateTime expireTime;

    @Schema(description = "Number of accounts", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "Number of accountsCan't be empty")
    private Integer accountCount;

    // ========== only【create】When the fields to be passed ==========

    @Schema(description = "User account", requiredMode = Schema.RequiredMode.REQUIRED, example = "yudao")
    @Pattern(regexp = "^[a-zA-Z0-9]{4,30}$", message = "User accountDepend on number、letter composition")
    @Size(min = 4, max = 30, message = "User accountlengthfor 4-30 Characters")
    private String username;

    @Schema(description = "password", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    @Length(min = 4, max = 16, message = "passwordlengthfor 4-16 Bit")
    private String password;

    @AssertTrue(message = "User account、passwordCan't be empty")
    @JsonIgnore
    public boolean isUsernameValid() {
        return id != null // Revisehour，No need for delivery
                || (ObjectUtil.isAllNotEmpty(username, password)); // When added, all must be passed username、password
    }

}
