// 예제 11.25 SecurityConfig 클래스

@Configuration
public class SecurityConfig
    extends WebSecurityConfigurerAdapter {

    @Autowired
    private InitialAuthenticationFilter initialAuthenticationFilter;

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Autowired
    private OtpAuthenticationProvider otpAuthenticationProvider;

    @Autowired
    private UsernamePasswordAuthenticationProvider usernamePasswordAuthenticationProvider;

    @Override
    protected void configure(AuthenticationManagerBuilder auth) {

        auth.authenticationProvider(
                otpAuthenticationProvider)
            .authenticationProvider(
                usernamePasswordAuthenticationProvider);
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {

        http.csrf().disable();
        http.addFilterAt(
                initialAuthenticationFilter,
                BasicAuthenticationFilter.class)
            .addFilterAfter(
                jwtAuthenticationFilter,
                BasicAuthenticationFilter.class
        );

        http.authorizeRequests()
            .anyRequest()
            .authenticated();
    }

    @Override
    @Bean
    protected AuthenticationManager authenticationManager()
        throws Exception {
            return super.authenticationManager();
    }
}