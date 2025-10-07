package com.giaphd.core.smb.framework.security.core.handler;

import static com.giaphd.core.smb.framework.common.exception.enums.GlobalErrorCodeConstants.FORBIDDEN;

import java.io.IOException;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;

import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.framework.common.util.servlet.ServletUtils;
import com.giaphd.core.smb.framework.security.core.util.SecurityFrameworkUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

/** No description provided. */
@Slf4j
@SuppressWarnings("JavadocReference")
public class AccessDeniedHandlerImpl implements AccessDeniedHandler {

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException e)
            throws IOException, ServletException {
        
        log.warn("[commence][User ({}) does not have sufficient permissions to access URL ({})]", request.getRequestURI(),
                SecurityFrameworkUtils.getLoginUserId(), e);
        
        ServletUtils.writeJSON(response, CommonResult.error(FORBIDDEN));
    }

}




