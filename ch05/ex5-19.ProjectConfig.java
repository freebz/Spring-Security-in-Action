// 예제 5.19 인증 방식을 양식 기반 로그인으로 변경

@Configuration
public class ProjectConfig
    extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http)
        throws Exception {
        http.formLogin();    
        http.authorizeRequests().anyRequest().authenticated();
    }
}