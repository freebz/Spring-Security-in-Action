// 예제 10.4 구성 클래스의 정의

@Configuration
public class ProjectConfig
    extends WebSecurityConfigurerAdapter {

    @Bean
    public UserDetailsService uds() {
        var uds = new InMemoryUserDetailsManager();

        var u1 = User.withUsername("mary")
                     .password("12345")
                     .authorities("READ")
                     .build();
        
        uds.createUser(u1);

        return uds;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.authorizeRequests()
            .anyRequest().authenticated();
        
        http.formLogin()
            .defaultSuccessUrl("/main", true);
    }
}