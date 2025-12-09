// 예제 7.10 관리자의 요청만 수락하도록 앱 구성

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {

    // 생략된 코드
    
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.httpBasic();
        
        http.authorizeRequests()
            .anyRequest().hasRole("ADMIN");
    }
}