// 예제 5.23 AuthenticationFailureHandler 구현

@Component
public class CustomAuthenticationFailureHandler
    implements AuthenticationFailureHandler {

    @Override
    public void onAuthenticationFailure(
        HttpServletRequest httpServletRequest,
        HttpServletResponse httpServletResponse,
        AuthenticationException e) {
        
        httpServletResponse
            .setHeader("failed", LocalDateTime.now().toString());
    }
}