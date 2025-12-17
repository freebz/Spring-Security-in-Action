// 예제 13.5 InMemoryClientDetailsService를 이용해 클라이언트 구성

@Configuration
@EnableAuthorizationServer
public class AuthServerConfig
    extends AuthorizationServerConfigurerAdapter {

    // 생략된 코드
    
    @Override
    public void configure(
        ClientDetailsServiceConfigurer clients)
        throws Exception {

        var service = new InMemoryClientDetailsService();

        var cd = new BaseClientDetails();
        cd.setClientId("client");
        cd.setClientSecret("secret");
        cd.setScope(List.of("read"));
        cd.setAuthorizedGrantTypes(List.of("password"));

        service.setClientDetailsStore(
            Map.of("client", cd));
        
        clients.withClientDetails(service);
    }
}