// 예제 17.6 구성 클래스

@Configuration
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class ProjectConfig {

    @Bean
    public UserDetailsService userDetailsService() {
        var uds = new InMemoryUserDetailsManager();

        var u1 = User.withUsername("nikolai")
                    .password("12345")
                    .authorities("read")
                    .build();
        
        var u2 = User.withUsername("julien")
                    .password("12345")
                    .authorities("write")
                    .build();
        
        uds.createUser(u1);
        uds.createUser(u2);

        return uds;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}