// 예제 13.9 권한 부여 서버를 위한 양식 로그인 인증 구성

@Configuration
public class WebSecurityConfig
    extends WebSecurityConfigurerAdapter {

    // 생략된 코드
    
    @Override
    protected void configure(HttpSecurity http)
        throws Exception {
            http.formLogin();
    }
}
