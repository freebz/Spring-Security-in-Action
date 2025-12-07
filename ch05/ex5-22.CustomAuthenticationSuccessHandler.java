// 예제 5.22 AuthenticationSuccessHandler 구현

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