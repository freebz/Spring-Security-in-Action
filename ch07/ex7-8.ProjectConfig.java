// 예제 7.8 더 복잡한 식을 이용하는 access() 메서드 적용

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {

    @Bean
    public UserDetailsService userDetailsService() {
        var manager = new InMemoryUserDetailsManager();

        var user1 = User.withUsername("john")
            .password("12345")
            .authorities("read")
            .build();
        
        var user2 = User.withUsername("jane")
            .password("12345")
            .authorities("read", "write", "delete")
            .build();
        
        manager.createUser(user1);
        manager.createUser(user2);

        return manager;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @Override
    protected void configure(HttpSecurity http)
        throws Exception {
        
        http.httpBasic();

        String expression =
            "hasAuthority('read') and !hasAuthority('delete')";

        http.authorizeRequests()
            .anyRequest()
            .access(expression);
    }
}