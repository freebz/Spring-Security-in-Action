// 예제 10.18 맞춤형 CsrfTokenRepository에 대한 구성 클래스

@Configuration
public class ProjectConfig extends WebSecurityConfigurerAdapter {

    @Bean
    public CsrfTokenRepository customTokenRepository() {
        return new CustomCsrfTokenRepository();
    }
    
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        
        http.csrf(c -> {
            c.csrfTokenRepository(customTokenRepository());
            c.ignoringAntMatchers("/ciao");
        });

        http.authorizeRequests()
            .anyRequest().permitAll();
    }
}