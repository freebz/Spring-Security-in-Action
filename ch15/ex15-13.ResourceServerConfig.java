// 예제 15.13 새로운 AccessTokenConverter 빈 정의

@Configuration
@EnableResourceServer
public class ResourceServerConfig
    extends ResourceServerConfigurerAdapter {

    // 생략된 코드

    @Bean
    public JwtAccessTokenConverter jwtAccessTokenConverter() {
        var converter =
            new AdditionalClaimsAccessTokenConverter();
        converter.setVerifierKey(publicKey);
        return converter;
    }
}