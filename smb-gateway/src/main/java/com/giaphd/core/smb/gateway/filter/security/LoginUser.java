package com.giaphd.core.smb.gateway.filter.security;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Login user information
 *
 * copy from smb-spring-boot-starter-security's LoginUser class
 *
 */
@Data
public class LoginUser {

    /**
     * User id
     */
    private Long id;
    /**
     * User type
     */
    private Integer userType;
    /**
     * Additional user information
     */
    private Map<String, String> info;
    /**
     * Tenant id
     */
    private Long tenantId;
    /**
     * Authorized scopes
     */
    private List<String> scopes;
    /**
     * Expiration time
     */
    private LocalDateTime expiresTime;

}