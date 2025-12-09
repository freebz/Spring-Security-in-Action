// 예제 7.3 UserDetailsService 선언과 사용자 할당

@Configuration
public class ProjectConfig {

    @Bean
    public UserDetailsService userDetailsService() {
        var manager = new InMemoryUserDetailsManager();

        var user1 = User.withUsername("john")
            .password("12345")
            .authorities("READ")
            .build();
        
        var user2 = User.withUsername("jane")
            .password("12345")
            .authorities("WRITE")
            .build();
        
        manager.createUser(user1);
        manager.createUser(user2);

        return manager;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}