// 예제 14.4 리소스 서버에 대한 자격 증명 추가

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
                .authorizedGrantTypes("password", "refresh_token")
                .scopes("read")
                    .and()
                .withClient("resourceserver")
                .secret("resourceserversecret");
    }
}