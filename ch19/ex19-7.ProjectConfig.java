// 예제 19.7 리액티브 앱을 위한 엔드포인트 권한 부여 구성

@Configuration
public class ProjectConfig {

    // 생략된 코드

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(
        ServerHttpSecurity http) {
        return http.authorizeExchange()
                .pathMatchers(HttpMethod.GET, "/hello")
                    .authenticated()
                .anyExchange()
                    .permitAll()
                .and().httpBasic()
                .and().build();
    }
}