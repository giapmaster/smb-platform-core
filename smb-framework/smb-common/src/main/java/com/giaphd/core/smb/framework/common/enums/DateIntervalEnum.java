package com.giaphd.core.smb.framework.common.enums;

import cn.hutool.core.util.ArrayUtil;
import com.giaphd.core.smb.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * Predefined date intervals used for statistics and reporting.
 */
@Getter
@AllArgsConstructor
public enum DateIntervalEnum implements ArrayValuable<Integer> {

    HOUR(0, "Hour"),
    DAY(1, "Day"),
    WEEK(2, "Week"),
    MONTH(3, "Month"),
    QUARTER(4, "Quarter"),
    YEAR(5, "Year");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(DateIntervalEnum::getInterval).toArray(Integer[]::new);

    /**
     * Interval identifier stored in the database.
     */
    private final Integer interval;
    /**
     * Human readable label.
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static DateIntervalEnum valueOf(Integer interval) {
        return ArrayUtil.firstMatch(item -> item.getInterval().equals(interval), DateIntervalEnum.values());
    }

}

