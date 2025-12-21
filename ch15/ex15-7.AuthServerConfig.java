// 예제 15.7 공개 키를 노출하는 권한 부여 서버의 구성 클래스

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
    
    @Override
    public void configure(
        AuthorizationServerSecurityConfigurer security) {
            security.tokenKeyAccess("isAuthenticated()");
    }
}