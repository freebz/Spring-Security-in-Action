// 예제 8.9 여러 경로에 적용될 구성 클래스 변경

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {

    // 샹략된 코드
    
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.httpBasic();

        http.authorizeRequests()
            .mvcMatchers( "/a/b/**")
                .authenticated()
            .anyRequest()
                .permitAll();
        http.csrf().disable();
    }
}