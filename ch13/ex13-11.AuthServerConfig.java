// 예제 13.11 갱신 토큰 추가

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
                .authorizedGrantTypes(
                    "password",
                    "refresh_token")
                .scopes("read");
    }
}