// 예제 13.6 메모리에서 ClientDetails 구성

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
                .scopes("read");
    }
}