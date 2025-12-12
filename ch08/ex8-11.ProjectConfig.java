// 예제 8.11 특정 숫자만 허용하게 권한 부여 구성

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {
    
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.httpBasic();

        http.authorizeRequests()
            .mvcMatchers("/product/{code:^[0-9]+$}")
                .permitAll()
            .anyRequest()
                .denyAll();
    }
}