package com.giaphd.core.smb.framework.tracer.core.filter;

import com.giaphd.core.smb.framework.common.util.monitor.TracerUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Filter that writes the current trace id into the HTTP response header.
 */
public class TraceFilter extends OncePerRequestFilter {

    /** Header used to expose the trace identifier. */
    private static final String HEADER_NAME_TRACE_ID = "trace-id";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        // Add the trace id to the response so callers can correlate requests.
        response.addHeader(HEADER_NAME_TRACE_ID, TracerUtils.getTraceId());
        // Continue the filter chain.
        chain.doFilter(request, response);
    }

}
