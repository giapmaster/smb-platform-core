package com.giaphd.core.smb.module.system.controller.admin.user.vo.user;

import java.util.List;
import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Schema(description = "Management backend - User import Response VO")
@Data
@Builder
public class UserImportRespVO {

    @Schema(description = "Create a successful username array", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<String> createUsernames;

    @Schema(description = "Updated successfully username array", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<String> updateUsernames;

    @Schema(description = "Import failed user collection,key as username,value For reasons for failure", requiredMode = Schema.RequiredMode.REQUIRED)
    private Map<String, String> failureUsernames;

}
