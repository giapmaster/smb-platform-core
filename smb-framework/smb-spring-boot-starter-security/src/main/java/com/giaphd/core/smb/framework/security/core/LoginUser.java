package com.giaphd.core.smb.framework.security.core;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonIgnore;

import cn.hutool.core.map.MapUtil;
import lombok.Data;

/** No description provided. */
@Data
public class LoginUser {

    public static final String INFO_KEY_NICKNAME = "nickname";
    public static final String INFO_KEY_DEPT_ID = "deptId";

    /** Id. */
    private Long id;
    /** User type. */
    private Integer userType;
    /** Info. */
    private Map<String, String> info;
    /** Tenant id. */
    private Long tenantId;
    /** Scopes. */
    private List<String> scopes;
    /** Expires time. */
    private LocalDateTime expiresTime;

    
    /** No description provided. */
    @JsonIgnore
    private Map<String, Object> context;
    /** Visit tenant id. */
    private Long visitTenantId;

    public void setContext(String key, Object value) {
        if (context == null) {
            context = new HashMap<>();
        }
        context.put(key, value);
    }

    public <T> T getContext(String key, Class<T> type) {
        return MapUtil.get(context, key, type);
    }

}




