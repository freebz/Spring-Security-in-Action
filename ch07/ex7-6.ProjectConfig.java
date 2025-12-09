// 예제 7.6 hasAnyAuthority() 메서드 적용

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {
    
    // 생략된 코드

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.httpBasic();

        http.authorizeRequests()
            .anyRequest()
                .hasAnyAuthority("WRITE", "READ");
    }
}