// 예제 11.21 InitialAuthenticationFilter 클래스

@Component
public class InitialAuthenticationFilter
    extends OncePerRequestFilter {

    @Autowired
    private AuthenticationManager manager;

    @Override
    protected void doFilterInternal(
        HttpServiceRequest request,
        HttpServletResponse response,
        FilterChain filterChain)
            throws ServiceException, IOException {
        // ...
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {

        return !request.getServletPath().equals("/login");
    }
}