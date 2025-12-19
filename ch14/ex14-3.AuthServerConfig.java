// 예제 14.3 check_token 엔드포인트에 대한 인증된 접근 허용

@Configuration
@EnableAuthorizationServer
public class AuthServerConfig
    extends AuthorizationServerConfigurerAdapter {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Override
    public void configure(
        ClientDetailsServiceConfigurer clients)
            throws Exception {
            
            clients.inMemory()
                .withClient("client")
                .secret("secret")
                .authorizedGrantTypes(
                    "password",
                    "refresh_token")
                .scopes("read");
    }
    
    @Override
    public void configure(
        AuthorizationServerEndpointsConfigurer endpoints) {
            endpoints.authenticationManager(authenticationManager);
    }

    public void configure(
        AuthorizationServerSecurityConfigurer security) {
            security.checkTokenAccess("isAuthenticated()");
    }
}