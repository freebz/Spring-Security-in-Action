// 예제 7.12 denyAll() 메서드로엔드포인트에 대한 접근 제한

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {

    // 생략된 코드
    
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.httpBasic();

        http.authorizeRequests()
            .anyRequest().denyAll();
    }
}