package com.giaphd.core.smb.framework.web.core.filter;

import cn.hutool.core.util.StrUtil;
import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.framework.common.util.servlet.ServletUtils;
import com.giaphd.core.smb.framework.web.core.util.WebFrameworkUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import static com.giaphd.core.smb.framework.common.exception.enums.GlobalErrorCodeConstants.DEMO_DENY;

/**
 * Demonstrate Filter, prohibit users from initiating write operations to avoid affecting test data
 *
 */
public class DemoFilter extends OncePerRequestFilter {

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String method = request.getMethod();
        return !StrUtil.equalsAnyIgnoreCase(method, "POST", "PUT", "DELETE")  // When writing, no filtering is performed
                || WebFrameworkUtils.getLoginUserId(request) == null; // No filtering is performed for non-logged-in users
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) {
        // Directly returns the result of DEMO_DENY. That is, the request does not continue.
        ServletUtils.writeJSON(response, CommonResult.error(DEMO_DENY));
    }

}

