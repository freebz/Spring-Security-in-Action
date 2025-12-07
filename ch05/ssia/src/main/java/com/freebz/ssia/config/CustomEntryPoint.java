// 예제 5.17 AuthenticationEntryPoint 구현

package com.freebz.ssia.config;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import javax.servlet.ServletException;

public class CustomEntryPoint
    implements AuthenticationEntryPoint {
    
    @Override
    public void commence(
        HttpServletRequest httpServletRequest,
        HttpServletResponse httpServletResponse,
        AuthenticationException e)
            throws IOException, ServletException {
            
            httpServletResponse
                .addHeader("message", "Luke, I am your father!");
            httpServletResponse
                .sendError(HttpStatus.UNAUTHORIZED.value());
        }
}