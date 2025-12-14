// 예제 10.3 구성 클래스에 맞춤형 필터 추가

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http)
        throws Exception {
        
        http.addFilterAfter(new CsrfTokenLogger(), CsrfFilter.class)
            .authorizeRequests()
                .anyRequest().permitAll();
    }
}