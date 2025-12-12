// 예제 8.8 첫 번째 시나리오 - /a 경로의 권한 부여 구성

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {

    // 생략된 코드

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.httpBasic();

        http.authorizeRequests()
            .mvcMatchers(HttpMethod.GET, "/a")
                .authenticated()
            .mvcMatchers(HttpMethod.POST, "/a")
                .permitAll()
            .anyRequest()
                .denyAll();
        
        http.csrf().disable();
    }
}