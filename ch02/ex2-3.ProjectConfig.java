// 예제 2.3 UserDetailsService 빈에 대한 구성 클래스

@Configuration
public class ProjectConfig {
  @Bean
  public UserDetailsService userDetailsService() {
    var userDetailsService =
        new InMemoryUserDetailsManager();
    return userDetailsService;
  }
}