package com.giaphd.core.smb.framework.security.core.service;

/** Security Framework Service. */
public interface SecurityFrameworkService {

    /** has Permission method. */
    boolean hasPermission(String permission);

    /** has Any Permissions method. */
    boolean hasAnyPermissions(String... permissions);

    /** has Role method. */
    boolean hasRole(String role);

    /** has Any Roles method. */
    boolean hasAnyRoles(String... roles);

    /** has Scope method. */
    boolean hasScope(String scope);

    /** has Any Scopes method. */
    boolean hasAnyScopes(String... scope);
}
