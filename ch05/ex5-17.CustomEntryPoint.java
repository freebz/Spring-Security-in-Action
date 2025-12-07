// 예제 5.17 AuthenticationEntryPoint 구현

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