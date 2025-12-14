// 예제 10.10 CSRF 보호를 구성하는 Customizer 객체

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http)
        throws Exception {
        
        http.csrf(c -> {
            c.ignoringAntMatchers("/ciao");
        });
        http.authorizeRequests()
            .anyRequest().permitAll();
    }
}