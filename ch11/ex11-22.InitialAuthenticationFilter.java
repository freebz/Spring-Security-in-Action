// 예제 11.22 UsernamePasswordAuthentication의 논리 구현

@Component
public class InitialAuthenticationFilter
    extends OncePerRequestFilter {

    // 생략된 코드

    @Override
    protected void doFilterInternal(
        HttpServiceRequest request,
        HttpServletResponse response,
        FilterChain filterChain)
            throws ServiceException, IOException {
        String username = request.getHeader("username");
        String password = request.getHeader("password");
        String code = request.getHeader("code");

        if (code == null) {
            Authentication a =
                new UsernamePasswordAuthentication(username, password);
            manager.authenticate(a);
        }
    }

    // 생략된 코드
}