// 예제 7.7 access() 메서드로 앤드포인트에 대한 접근 구성

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {

    // 생략된 코드

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.httpBasic();

        http.authorizeRequests()
            .anyRequest()
                .access("hasAuthority('WRITE')");
    }
}