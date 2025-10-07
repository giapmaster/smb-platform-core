package com.giaphd.core.smb.framework.ip.core.enums;

import com.giaphd.core.smb.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * Supported administrative area levels.
 */
@AllArgsConstructor
@Getter
public enum AreaTypeEnum implements ArrayValuable<Integer> {

    COUNTRY(1, "Country"),
    PROVINCE(2, "Province"),
    CITY(3, "City"),
    DISTRICT(4, "District"),
    ;

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(AreaTypeEnum::getType).toArray(Integer[]::new);

    /** Numeric type identifier. */
    private final Integer type;
    /** Human readable name. */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}
