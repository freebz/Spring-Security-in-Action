// 예제 9.9 OncePerRequestFilter 클래스 확장

package com.freebz.ssia.filters;


import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.logging.Logger;

public class AuthenticationLoggingFilter
    extends OncePerRequestFilter {

    private final Logger logger =
        Logger.getLogger(AuthenticationLoggingFilter.class.getName());
    
    @Override
    protected void doFilterInternal(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain) throws
            IOException, ServletException {
            
            String requestId = request.getHeader("Request-Id");
            
            logger.info("Successfully authenticated request with id " + requestId);

            filterChain.doFilter(request, response);
    }
}