// 예제 5.15 HTTP Basic 인증 방식 설정

@Configuration
public class ProjectConfig
    extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http)
        throws Exception {
        http.httpBasic();
    }
}