// 예제 3.19 구성 클래스에 JdbcUserDetailManager 등록

@Configuration
public class ProjectConfig {

    @Bean
    public UserDetailsService userDetailsService(dataSource dataSource) {
        return new JdbcUserDetailsManager(dataSource);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}