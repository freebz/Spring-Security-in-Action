// 예제 5.3 AuthenticationProvider의 supports() 메서드 재정의

@Component
public class CustomAuthenticationProvider
    implements AuthenticationProvider {
    
    // 생략된 코드

    @Override
    public boolean supports(Class<?> authenticationType) {
        return authenticationType.equals(UsernamePasswordAuthenticationToken.class);
    }
}