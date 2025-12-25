// 예제 17.12 컨텍스트에 SecurityEvaluationContextExtension 추가

@Configuration
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class ProjectConfig {

    @Bean
    public SecurityEvaluationContextExtension
        securityEvaluationContextExtension() {
        
        return new SecurityEvaluationContextExtension();
    }

    // UserDetailsService 및 PasswordEncoder의 생략된 선언
}