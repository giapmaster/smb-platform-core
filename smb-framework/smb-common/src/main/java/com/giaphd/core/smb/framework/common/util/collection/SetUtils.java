package com.giaphd.core.smb.framework.common.util.collection;

import cn.hutool.core.collection.CollUtil;

import java.util.Set;

/** Set Utils. */
public class SetUtils {

    @SafeVarargs
    public static <T> Set<T> asSet(T... objs) {
        return CollUtil.newHashSet(objs);
    }

}



