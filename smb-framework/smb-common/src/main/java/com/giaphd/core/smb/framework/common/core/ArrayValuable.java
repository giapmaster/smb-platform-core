package com.giaphd.core.smb.framework.common.core;

/**
 * Contract for objects that expose their values as an array.
 */
public interface ArrayValuable<T> {

    /**
     * Return an array representation of the value(s).
     */
    T[] array();

}

