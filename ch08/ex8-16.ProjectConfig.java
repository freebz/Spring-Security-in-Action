// 예제 8.16 정규식 선택기를 이용하는 구성 클래스

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {

    @Bean
    public UserDetailsService userDetailsService() {
        var uds = new InMemoryUserDetailsManager();

        var u1 = User.withUsername("john")
                    .password("12345")
                    .authorities("read")
                    .build();
        
        var u2 = User.withUsername("jane")
                    .password("12345")
                    .authorities("read", "premium")
                    .build();
        
        uds.createUser(u1);
        uds.createUser(u2);

        return uds;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.httpBasic();

        http.authorizeRequests()
            .regexMatchers(".*/(us|uk|ca)+/(en|fr).*")
                .authenticated()
            .anyRequest()
                .hasAuthority("premium");
    }
}