// 예제 16.7 전역 메서드 보안을 활성화하고 사용자를 정의

@Configuration
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class ProjectConfig {

    @Bean
    public UserDetailsService userDetailsService() {
        var service = new InMemoryUserDetailsManager();

        var u1 = User.withUsername("natalie")
                    .password("12345")
                    .authorities("read")
                    .build();
        
        var u2 = User.withUsername("emma")
                    .password("12345")
                    .authorities("write")
                    .build();
        
        service.createUser(u1);
        service.createUser(u2);
        
        return service;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}