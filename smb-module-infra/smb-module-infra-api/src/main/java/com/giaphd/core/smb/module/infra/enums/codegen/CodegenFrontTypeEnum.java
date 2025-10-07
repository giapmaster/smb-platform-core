package com.giaphd.core.smb.module.infra.enums.codegen;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Enum of front-end types for code generation
 *
 */
@AllArgsConstructor
@Getter
public enum CodegenFrontTypeEnum {

    VUE2_ELEMENT_UI(10), // Vue2 Element UI standard template

    VUE3_ELEMENT_PLUS(20), // Vue3 Element Plus standard template

    VUE3_VBEN2_ANTD_SCHEMA(30), // Vue3 VBEN2 + ANTD + Schema template

    VUE3_VBEN5_ANTD_SCHEMA(40), // Vue3 VBEN5 + ANTD + schema template
    VUE3_VBEN5_ANTD_GENERAL(41), // Vue3 VBEN5 + ANTD standard template

    // TODO @puhui999: maybe 50,51 would be better;
    VUE3_VBEN5_EP_SCHEMA(42), // Vue3 VBEN5 + EP + schema template
    VUE3_VBEN5_EP_GENERAL(43), // Vue3 VBEN5 + EP standard template
    ;

    /**
     * Type
     */
    private final Integer type;

}
