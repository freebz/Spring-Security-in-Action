// 예제 12.2 구성 클래스

@Configuration
public class ProjectConfig
    extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.oauth2Login();

        http.authorizeRequests()
            .anyRequest()
                .authenticated();
    }
}