package com.giaphd.core.smb.module.infra.enums.codegen;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Fields of code generator HTML Show enumeration
 */
@AllArgsConstructor
@Getter
public enum CodegenColumnHtmlTypeEnum {

    INPUT("input"), // Text box
    TEXTAREA("textarea"), // Text field
    SELECT("select"), // Pull down box
    RADIO("radio"), // Radio box
    CHECKBOX("checkbox"), // Check box
    DATETIME("datetime"), // Date control
    IMAGE_UPLOAD("imageUpload"), // Upload pictures
    FILE_UPLOAD("fileUpload"), // Upload file
    EDITOR("editor"), // Rich text control
    ;

    /**
     * condition
     */
    private final String type;

}
