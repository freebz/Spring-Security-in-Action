// 예제 7.4 모든 사용자가 인증 없이 모든 엔드포인트에 접근할 수 있게 구성

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {

    // 생략된 코드

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.httpBasic();

        http.authorizeRequests()
            .anyRequest().permitAll();
    }
}