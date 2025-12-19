// 예제 14.7 리소스 서버의 구성 클래스

@Configuration
@EnableResourceServer
public class ResourceServerConfig
    extends WebSecurityConfigurerAdapter {

    @Autowired
    private DataSource dataSource;

    @Override
    public void configure(
        ResourceServerSecurityConfigurer resources) {
        
        resources.tokenStore(tokenStore());
    }

    @Bean
    public TokenStore tokenStore() {
        return new JdbcTokenStore(dataSource);
    }
}