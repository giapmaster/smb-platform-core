package com.giaphd.core.smb.module.system.enums.permission;

import java.util.Arrays;

import com.giaphd.core.smb.framework.common.core.ArrayValuable;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Data range enumeration class
 *
 * Used to implement data-level permissions
 *
 * @author Taro path source code
 */
@Getter
@AllArgsConstructor
public enum DataScopeEnum implements ArrayValuable<Integer> {

    ALL(1), // All data permissions

    DEPT_CUSTOM(2), // Specify department data permissions
    DEPT_ONLY(3), // Department data permissions
    DEPT_AND_CHILD(4), // Department and the following data permissions

    SELF(5); // Only the data permissions

    /**
     * scope
     */
    private final Integer scope;

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(DataScopeEnum::getScope).toArray(Integer[]::new);

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

}
