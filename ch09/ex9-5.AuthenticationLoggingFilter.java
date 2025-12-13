// 예제 9.5 요청을 기록하는 필터 정의

public class AuthenticationLoggingFilter implements Filter {

    private final Logger logger =
        Logger.getLogger(
        AuthenticationLoggingFilter.class.getName());
    @Override
    public void doFilter(
        ServletRequest request,
        ServletResponse response,
        FilterChain filterChain)
            throws IOException, ServletException {
            
            var httpRequest = (HttpServletRequest) request;

            var requestId =
                httpRequest.getHeader("Request-Id");
            
            logger.info("Successfully authenticated request with id " + requestId);

            filterChain.doFilter(request, response);
    }
}