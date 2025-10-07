package com.giaphd.core.smb.framework.datapermission.core.aop;

import com.giaphd.core.smb.framework.datapermission.core.annotation.DataPermission;
import com.alibaba.ttl.TransmittableThreadLocal;

import java.util.LinkedList;
import java.util.List;

/**
 * Thread-local context holder for active {@link DataPermission} annotations.
 */
public class DataPermissionContextHolder {

    /** Stack of data-permission annotations for the current thread. */
    private static final ThreadLocal<LinkedList<DataPermission>> DATA_PERMISSIONS =
            TransmittableThreadLocal.withInitial(LinkedList::new);

    /**
     * Obtain the current (last pushed) annotation.
     */
    public static DataPermission get() {
        return DATA_PERMISSIONS.get().peekLast();
    }

    /**
     * Push a new annotation onto the stack.
     */
    public static void add(DataPermission dataPermission) {
        DATA_PERMISSIONS.get().addLast(dataPermission);
    }

    /**
     * Pop the most recent annotation from the stack.
     */
    public static DataPermission remove() {
        DataPermission dataPermission = DATA_PERMISSIONS.get().removeLast();
        if (DATA_PERMISSIONS.get().isEmpty()) {
            DATA_PERMISSIONS.remove();
        }
        return dataPermission;
    }

    /**
     * Return all annotations currently stored for the thread.
     */
    public static List<DataPermission> getAll() {
        return DATA_PERMISSIONS.get();
    }

    /**
     * Clear the thread-local state entirely.
     */
    public static void clear() {
        DATA_PERMISSIONS.remove();
    }

}
