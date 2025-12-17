// 예제 13.8 다른 그랜트 유형의 클라이언트 구성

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

                .withClient("client1")
                .secret("secret1")
                .authorizedGrantTypes("authorization_code")
                .scopes("read")
                .redirectUris("http://localhost:9090/home")
                    .and()

                .withClient("client2")
                .secret("secret2")
                .authorizedGrantTypes(
                    "authorization_code", "password", "refresh_token")
                .scopes("read")
                .redirectUris("http://localhost:9090/home");
    }
    
    @Override
    public void configure(
        AuthorizationServerEndpointsConfigurer endpoints) {
            endpoints.authenticationManager(authenticationManager);
    }
}