package com.giaphd.core.smb.module.infra.enums.codegen;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Code generated VO Type enumeration
 *
 * Current role:Controller New、Revise、When responding, use VO still DO
 * Note: Not included Controller paging parameters!
 *
 * @author Taro path source code
 */
@AllArgsConstructor
@Getter
public enum CodegenVOTypeEnum {

    VO(10, "VO"),
    DO(20, "DO");

    /**
     * Scene
     */
    private final Integer type;
    /**
     * Scenename
     */
    private final String name;

}
