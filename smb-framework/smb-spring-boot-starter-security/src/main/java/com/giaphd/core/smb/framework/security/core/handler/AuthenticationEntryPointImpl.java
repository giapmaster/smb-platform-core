package com.giaphd.core.smb.framework.security.core.handler;

import static com.giaphd.core.smb.framework.common.exception.enums.GlobalErrorCodeConstants.UNAUTHORIZED;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.framework.common.util.servlet.ServletUtils;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

/** No description provided. */
@Slf4j
@SuppressWarnings("JavadocReference") 
public class AuthenticationEntryPointImpl implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException e) {
        log.debug("[commence][When accessing URL({}), you are not logged in]", request.getRequestURI(), e);
        
        ServletUtils.writeJSON(response, CommonResult.error(UNAUTHORIZED));
    }

}




