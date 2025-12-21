// 예제 15.5 권한 부여 서버와 비밀 키의 구성 클래스

@Configuration
@EnableAuthorizationServer
public class AuthServerConfig
    extends AuthorizationServerConfigurerAdapter {

    @Value("${password}")
    private String password;

    @Value("${privateKey}")
    private String privateKey;

    @Value("${alias}")
    private String alias;

    @Autowired
    private AuthenticationManager authenticationManager;

    // 생략된 코드

    @Bean
    public JwtAccessTokenConverter jwtAccessTokenConverter() {
        var converter = new JwtAccessTokenConverter();

        KeyStoreKeyFactory keyStoreKeyFactory =
            new KeyStoreKeyFactory(
                new ClassPathResource(privateKey),
                    password.toCharArray()
            );
        
        converter.setKeyPair(
            keyStoreKeyFactory.getKeyPair(alias));
        
        return converter;
    }
}