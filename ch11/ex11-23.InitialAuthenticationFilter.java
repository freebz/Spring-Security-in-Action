// 예제 11.23 OptAuthentication의 논리 구현

@Component
public class InitialAuthenticationFilter
    extends OncePerRequestFilter {

    @Autowired
    private AuthenticationManager manager;

    @Value("${jwt.signing.key}")
    private String signingKey;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
        throws ServletException, IOException {

        String username = request.getHeader("username");
        String password = request.getHeader("password");
        String code = request.getHeader("code");

        if (code == null) {
            Authentication a =
                new UsernamePasswordAuthentication(username, password);
            manager.authenticate(a);
        } else {
            Authentication a =
                new OtpAuthentication(username, code);
            
            a = manager.authenticate(a);

            SecretKey key = Keys.hmacShaKeyFor(
                signingKey.getBytes(
                    StandardCharsets.UTF_8));
            
            String jwt = Jwts.builder()
                    .setClaims(Map.of("username", username))
                    .signWith(key)
                    .compact();
            response.setHeader("Authorization", jwt);
        }
    }

    // 생략된 코드
}