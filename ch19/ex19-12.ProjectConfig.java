// 예제 19.12 구성 클래스

@Configuration
public class ProjectConfig {

    @Value("${jwk.endpoint}")
    private String jwkEndpoint;

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(
        ServerHttpSecurity http) {

        return http.authorizeExchange()
                        .anyExchange().authenticated()
                    .and().oauth2ResourceServer()
                        .jwt(jwtSpec -> {
                            jwtSpec.jwkSetUri(jwkEndpoint);
                        })
                    .and().build();
    }
}