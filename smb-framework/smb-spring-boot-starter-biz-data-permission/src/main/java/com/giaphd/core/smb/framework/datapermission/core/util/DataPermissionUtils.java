package com.giaphd.core.smb.framework.datapermission.core.util;

import com.giaphd.core.smb.framework.datapermission.core.annotation.DataPermission;
import com.giaphd.core.smb.framework.datapermission.core.aop.DataPermissionContextHolder;
import lombok.SneakyThrows;

import java.util.concurrent.Callable;

/**
 * Utility helpers for temporarily disabling data-permission rules.
 */
public class DataPermissionUtils {

    private static DataPermission DATA_PERMISSION_DISABLE;

    @DataPermission(enable = false)
    @SneakyThrows
    private static DataPermission getDisableDataPermissionDisable() {
        if (DATA_PERMISSION_DISABLE == null) {
            DATA_PERMISSION_DISABLE = DataPermissionUtils.class
                    .getDeclaredMethod("getDisableDataPermissionDisable")
                    .getAnnotation(DataPermission.class);
        }
        return DATA_PERMISSION_DISABLE;
    }

    /**
     * Execute the runnable with data-permission disabled.
     */
    public static void executeIgnore(Runnable runnable) {
        addDisableDataPermission();
        try {
            runnable.run();
        } finally {
            removeDataPermission();
        }
    }

    /**
     * Execute the callable with data-permission disabled.
     */
    @SneakyThrows
    public static <T> T executeIgnore(Callable<T> callable) {
        addDisableDataPermission();
        try {
            return callable.call();
        } finally {
            removeDataPermission();
        }
    }

    /**
     * Push a marker entry indicating data-permission should be skipped.
     */
    public static void addDisableDataPermission(){
        DataPermission dataPermission = getDisableDataPermissionDisable();
        DataPermissionContextHolder.add(dataPermission);
    }

    public static void removeDataPermission(){
        DataPermissionContextHolder.remove();
    }

}



