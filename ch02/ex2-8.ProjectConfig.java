// 예제 2.8 permitAll()을 이용해 권한 부여 구성 변경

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