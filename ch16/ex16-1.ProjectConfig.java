// 예제 16.1 전역 메서드 보안 활성화

@Configuration
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class ProjectConfig {
}