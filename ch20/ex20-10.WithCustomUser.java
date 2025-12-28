// 예제 20.10 맞춤형 어노테이션을 SecurityContext 팩터리 클래스와 연결

@Retention(RetentionPolicy.RUNTIME)
@WithSecurityContext(factory = CustomSecurityContextFactory.class)
public @interface WithCustomUser {

    String username();
}