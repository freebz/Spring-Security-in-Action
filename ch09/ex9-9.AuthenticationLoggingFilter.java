// 예제 9.9 OncePerRequestFilter 클래스 확장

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