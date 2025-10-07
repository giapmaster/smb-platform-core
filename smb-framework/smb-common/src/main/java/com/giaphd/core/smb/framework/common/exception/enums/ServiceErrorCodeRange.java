package com.giaphd.core.smb.framework.common.exception.enums;

/**
 * Documentation of reserved error-code ranges for each business module.
 *
 * <p>Error codes follow the structure <code>X-XXX-XXX-XXX</code> where:</p>
 * <ul>
 *   <li>The first digit identifies the platform (1 = SaaS platform).</li>
 *   <li>The next two digits identify the first-level domain (infra, system, report...).</li>
 *   <li>The following three digits denote the second-level domain (OAuth, user, order...).</li>
 *   <li>The final three digits are available for the specific feature.</li>
 * </ul>
 *
 * <p>Example allocations:</p>
 * <ul>
 *   <li>Infra module: [1-001-000-000 ~ 1-002-000-000)</li>
 *   <li>System module: [1-002-000-000 ~ 1-003-000-000)</li>
 *   <li>Report module: [1-003-000-000 ~ 1-004-000-000)</li>
 *   <li>Member module: [1-004-000-000 ~ 1-005-000-000)</li>
 *   <li>MP module: [1-006-000-000 ~ 1-007-000-000)</li>
 *   <li>Pay module: [1-007-000-000 ~ 1-008-000-000)</li>
 *   <li>BPM module: [1-009-000-000 ~ 1-010-000-000)</li>
 *   <li>Product module: [1-008-000-000 ~ 1-009-000-000)</li>
 *   <li>Trade module: [1-011-000-000 ~ 1-012-000-000)</li>
 *   <li>Promotion module: [1-013-000-000 ~ 1-014-000-000)</li>
 *   <li>CRM module: [1-020-000-000 ~ 1-021-000-000)</li>
 *   <li>AI module: [1-022-000-000 ~ 1-023-000-000)</li>
 * </ul>
 */
public class ServiceErrorCodeRange {

    private ServiceErrorCodeRange() {
    }

}

