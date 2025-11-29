// 예제 2.9 configure()에서 UserDetailsService와 PasswordEncoder 설정

@Configuration
public class ProjectConfig
    extends WebSecurityConfigurerAdapter {

    // 생략된 코드
    
    @Override
    protected void configure(
            AuthenticationManagerBuilder auth)
                throws Exception {
        var userDetailsService =
            new InMemoryUserDetailsManager();

        var user = User.withUsername("john")
            .password("12345")
            .authorities("read")
            .build();
        
        userDetailsService.createUser(user);

        auth.userDetailsService(userDetailsService)
            .passwordEncoder(NoOpPasswordEncoder.getInstance());
    }
}