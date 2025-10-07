package com.giaphd.core.smb.module.infra.enums.codegen;

import java.util.Objects;

import com.giaphd.core.smb.framework.common.util.object.ObjectUtils;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Code generation template types
 *
 */
@AllArgsConstructor
@Getter
public enum CodegenTemplateTypeEnum {

    ONE(1), // Single table (CRUD)
    TREE(2), // Tree table (CRUD)

    MASTER_NORMAL(10), // Master-detail - master table - normal mode
    MASTER_ERP(11), // Master-detail - master table - ERP mode
    MASTER_INNER(12), // Master-detail - master table - inner-embedded mode
    SUB(15), // Master-detail - sub table
    ;

    /**
     * Type
     */
    private final Integer type;

    /**
     * Is it the primary table?
     *
     * @param type Type
     * @return Is it the main table?
     */
    public static boolean isMaster(Integer type) {
        return ObjectUtils.equalsAny(type,
                MASTER_NORMAL.type, MASTER_ERP.type, MASTER_INNER.type);
    }

    /**
     * Is it a tree table?
     *
     * @param type Type
     * @return Is tree table
     */
    public static boolean isTree(Integer type) {
        return Objects.equals(type, TREE.type);
    }

}
