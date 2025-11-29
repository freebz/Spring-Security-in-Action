// 예제 2.7 HttpSecurity 매개 변수로 구성 변경

@Configuration
public class ProjectConfig
    extends WebSecurityConfigurerAdapter {
    // 생략된 코드
    
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.httpBasic();
        http.authorizeRequests()
            .anyRequest().authenticated();
    }
}