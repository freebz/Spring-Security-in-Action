// 예제 12.5 구성 클래스에서 ClientRegistration 객체 구축

@Configuration
public class ProjectConfig
    extends WebSecurityConfigurerAdapter {

    private ClientRegistration clientRegistration() {
        return CommonOAuth2Provider.GITHUB
                .getBuilder("github")
                .clientId("a7553955a0c534ec5e6b")
                .clientSecret("1795b30b425ebb79e424afa51913f1c724da0dbb")
                .build();
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.oauth2Login();

        http.authorizeRequests()
            .anyRequest()
                .authenticated();
    }
}