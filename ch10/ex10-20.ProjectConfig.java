// 예제 10.20 구성 클래스의 정의

@Configuration
public class ProjectConfig
    extends WebSecurityConfigurerAdapter {
        
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.csrf().disable();
        
        http.authorizeRequests()
            .anyRequest().permitAll();
    }
}