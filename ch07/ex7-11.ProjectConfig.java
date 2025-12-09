// 예제 7.11 roles() 메서드로 역할 설정

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {

    @Bean
    public UserDetailsService userDetailsService() {
        var manager = new InMemoryUserDetailsManager();

        var user1 = User.withUsername("john")
            .password("12345")
            .roles("ADMIN")
            .build();
        
        var user2 = User.withUsername("jane")
            .password("12345")
            .roles("MANAGER")
            .build();
        
        manager.createUser(user1);
        manager.createUser(user2);

        return manager;
    }

    // 생략된 코드
}