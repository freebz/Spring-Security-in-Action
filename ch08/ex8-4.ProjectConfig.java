// 예제 8.4 나머지 엔드포인트에 인증되지 않은 접근 요청을 허용하도록 명시적으로 지정

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {

    // 생략된 코드
    
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.httpBasic();

        http.authorizeRequests()
            .mvcMatchers("/hello").hasRole("ADMIN")
            .mvcMatchers("/ciao").hasRole("MANAGER")
            .anyRequest().permitAll();
    }
}