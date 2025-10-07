package com.giaphd.core.smb.framework.common.enums;

import com.giaphd.core.smb.framework.common.core.ArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * Logical client terminals supported by the platform.
 */
@RequiredArgsConstructor
@Getter
public enum TerminalEnum implements ArrayValuable<Integer> {

    UNKNOWN(0, "Unknown"),
    WECHAT_MINI_PROGRAM(10, "WeChat mini program"),
    WECHAT_WAP(11, "WeChat mobile web"),
    H5(20, "H5 web"),
    APP(31, "Native app"),
    ;

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(TerminalEnum::getTerminal).toArray(Integer[]::new);

    /**
     * Terminal identifier stored with tokens.
     */
    private final Integer terminal;
    /**
     * Display name for analytics.
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }
}

