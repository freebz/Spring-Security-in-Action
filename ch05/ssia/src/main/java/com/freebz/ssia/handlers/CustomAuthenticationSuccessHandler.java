// 예제 5.22 AuthenticationSuccessHandler 구현

package com.freebz.ssia.handlers;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class CustomAuthenticationSuccessHandler
    implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(
        HttpServletRequest httpServletRequest,
        HttpServletResponse httpServletResponse,
        Authentication authentication)
            throws IOException {

            var authorities = authentication.getAuthorities();

            var auth =
                authorities.stream()
                    .filter(a -> a.getAuthority().equals("read"))
                    .findFirst();

            if (auth.isPresent()) {
                httpServletResponse
                    .sendRedirect("/home");
            } else {
                httpServletResponse
                    .sendRedirect("/error");
            }
    }
}