// 예제 19.11 구성 클래스

@Configuration
@EnableReactiveMethodSecurity
public class ProjectConfig {

    @Bean
    public ReactiveUserDetailsService userDetailsService() {
        var  u1 = User.withUsername("john")
                    .password("12345")
                    .roles("ADMIN")
                    .build();
        
        var u2 = User.withUsername("bill")
                    .password("12345")
                    .roles("REGULAR_USER")
                    .build();

        var uds = new MapReactiveUserDetailsService(u1, u2);

        return uds;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}