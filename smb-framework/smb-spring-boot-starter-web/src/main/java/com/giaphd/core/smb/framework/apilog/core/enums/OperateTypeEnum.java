package com.giaphd.core.smb.framework.apilog.core.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/** No description provided. */
@Getter
@AllArgsConstructor
public enum OperateTypeEnum {

    /** GET method. */
    GET(1),
    /** CREATE method. */
    CREATE(2),
    /** UPDATE method. */
    UPDATE(3),
    /** DELETE method. */
    DELETE(4),
    /** EXPORT method. */
    EXPORT(5),
    /** IMPORT method. */
    IMPORT(6),
    /** OTHER method. */
    OTHER(0);

    /** Type. */
    private final Integer type;

}




