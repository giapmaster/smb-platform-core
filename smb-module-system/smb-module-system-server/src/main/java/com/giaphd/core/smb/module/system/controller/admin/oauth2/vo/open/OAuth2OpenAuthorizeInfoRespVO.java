package com.giaphd.core.smb.module.system.controller.admin.oauth2.vo.open;

import java.util.List;

import com.giaphd.core.smb.framework.common.core.KeyValue;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Management backend - Authorization page information Response VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OAuth2OpenAuthorizeInfoRespVO {

    /**
     * Client
     */
    private Client client;

    @Schema(description = "scope Selected information,use List Ensure orderlinessKey yes scope,Value foryesNo", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<KeyValue<String, Boolean>> scopes;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Client {

        @Schema(description = "Application name", requiredMode = Schema.RequiredMode.REQUIRED, example = "Potato")
        private String name;

        @Schema(description = "Application icon", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn/xx.png")
        private String logo;

    }

}
