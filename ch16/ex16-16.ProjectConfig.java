// 예제 16.16 구성 클래스에서 PermissionEvaluator 구성

@Configuration
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class ProjectConfig
    extends GlobalMethodSecurityConfiguration {

    @Autowired
    private DocumentsPermissionEvaluator evaluator;

    @Override
    protected MethodSecurityExpressionHandler createExpressionHandler() {
        var expressionHandler =
            new DefaultMethodSecurityExpressionHandler();
        
        expressionHandler.setPermissionEvaluator(evaluator);

        return expressionHandler;
    }

    // UserDetailsService 및 PasswordEncoder 빈의 생략된 정의
}