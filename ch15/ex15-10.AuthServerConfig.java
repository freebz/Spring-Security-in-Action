// 예제 15.10 TokenEnhancer 객체 구성

@Configuration
@EnableAuthorizationServer
public class AuthServerConfig
    extends AuthorizationServerConfigurerAdapter {

// 생략된 코드
    
    @Override
    public void configure(
        AuthorizationServerEndpointsConfigurer endpoints) {

        TokenEnhancerChain tokenEnhancerChain
            = new TokenEnhancerChain();
        
        var tokenEnhancers =
            List.of(new CustomTokenEnhancer(),
                    jwtAccessTokenConverter());
        
        tokenEnhancerChain
            .setTokenEnhancers(tokenEnhancers);
        
        endpoints
                .authenticationManager(authenticationManager)
                .tokenStore(tokenStore())
                .tokenEnhancer(tokenEnhancerChain);
    }
}