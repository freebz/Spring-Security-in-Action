// 예제 13.2 WebSecurityConfig 클래스에서 사용자 관리를 위한 구성

@Configuration
public class WebSecurityConfig {

    @Bean
    public UserDetailsService uds() {
        var uds = new InMemoryUserDetailsManager();

        var u = User.withUsername("john")
                    .password("12345")
                    .authorities("read")
                    .build();
        
        uds.createUser(u);
        return uds;
    }
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}
