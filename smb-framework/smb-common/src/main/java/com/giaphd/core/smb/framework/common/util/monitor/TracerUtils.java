package com.giaphd.core.smb.framework.common.util.monitor;

import org.apache.skywalking.apm.toolkit.trace.TraceContext;

/** Tracer Utils. */
public class TracerUtils {

    /** Tracer Utils method. */
    private TracerUtils() {
    }

    /** get Trace Id method. */
    public static String getTraceId() {
        return TraceContext.traceId();
    }

}



