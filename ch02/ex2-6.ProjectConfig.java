// 예제 2.6 WebSecurityConfigurerAdapter 확장

@Configuration
public class ProjectConfig
    extends WebSecurityConfigurerAdapter {

    // 생략된 코드
    
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        // ...
    }
}