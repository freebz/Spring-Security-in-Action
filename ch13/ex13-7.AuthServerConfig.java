// 예제 13.7 승인 코드 그랜트 유형 설정

@Configuration
@EnableAuthorizationServer
public class AuthServerConfig
    extends AuthorizationServerConfigurerAdapter {

        // 생략된 코드
    
    @Override
    public void configure(
        ClientDetailsServiceConfigurer clients)
            throws Exception {

            clients.inMemory()
                .withClient("client")
                .secret("secret")
                .authorizedGrantTypes("password")
                .scopes("read")
                .redirectUris("http://localhost:9090/home");
    }
    
    @Override
    public void configure(
        AuthorizationServerEndpointsConfigurer endpoints) {
            endpoints.authenticationManager(authenticationManager);
    }
}