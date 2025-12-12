// 예제 8.14 앤트 선택기를 이용하는 구성 클래스

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.httpBasic();

        http.authorizeRequests()
            .antMatchers("/hello").authenticated();
    }
}