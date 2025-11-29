// 예제 2.13 AuthenticationProvider 인터페이스 구현

@Component
public class CustomAuthenticationProvider implements AuthenticationProvider {

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {

        // 인증 논리를 추가할 위치
    }

    @Override
    public boolean supports(Class<?> authenticationType) {

        // Authentication 형식의 구현을 추가할 위치
    }
}