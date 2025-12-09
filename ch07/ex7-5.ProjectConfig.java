// 예제 7.5 WRITE 권한이 있는 사용자만 접근 허용

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {
    
    // 생략된 코드

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.httpBasic();

        http.authorizeRequests()
            .anyRequest()
            .hasAuthority("WRITE");
    }
}