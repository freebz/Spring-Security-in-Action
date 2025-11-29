// 예제 2.4 User 빌더 클래스로 UserDetailsService에 필요한 사용자 생성

@Configuration
public class ProjectConfig {

    @Bean
    public UserDetailsService userDetailsService() {
        var userDetailsService =
            new InMemoryUserDetailsManager();
    
        var user = User.withUsername("john")
            .password("12345")
            .authorities("read")
            .build();
        userDetailsService.createUser(user);
        
        return userDetailsService;
    }
}