// 예제 19.9 getRequestPath() 및 isAdmin() 메서드의 정의

@Configuration
public class ProjectConfig {

    // 생략된 코드
    
    private String getRequestPath(AuthorizationContext c) {
        return c.getExchange()
                .getRequest()
                .getPath()
                .toString();
    }

    private Function<Authentication, Boolean> isAdmin() {
        return p ->
            p.getAuthorities().stream()
             .anyMatch(e -> e.getAuthority().equals("ROLE_ADMIN"));
    }
}