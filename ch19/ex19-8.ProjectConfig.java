// 예제 19.8 access() 메서드를 이용한 규칙 구성 구현

@Configuration
public class ProjectConfig {

    // 생략된 코드

    @Bean
    public SecurityWebFilterChain
        securityWebFilterChain(ServerHttpSecurity http) {

        return http.authorizeExchange()
                .anyExchange()
                    .access(this::getAuthorizationDecisionMono)
                .and().httpBasic()
                .and().build();
    }

    private Mono<AuthorizationDecision>
        getAuthorizationDecisionMono(
            Mono<Authentication> a,
            AuthorizationContext c) {

        String path = getRequestPath(c);

        boolean restrictedTime =
            LocalTime.now().isAfter(LocalTime.NOON);
        
        if(path.equals("/hello")) {
            return a.map(isAdmin())
                    .map(auth -> auth && !restrictedTime)
                    .map(AuthorizationDecision::new);
        }
        return Mono.just(new AuthorizationDecision(false));
    }

    // 생략된 코드
}