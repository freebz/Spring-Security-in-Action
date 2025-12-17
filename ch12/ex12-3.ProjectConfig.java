// 예제 12.3 ClientRegistration 인스턴스 만들기

ClientRegistration cr =
    ClientRegistration.withRegistrationId("github")
        .clientId("a7553955a0c534ec5e6b")
        .clientSecret("1795b30b425ebb79e424afa51913f1c724da0dbb")
        .scope(new String[]{"read:user"})
        .authorizationUri("https://github.com/login/oauth/authorize")
        .userInfoUri("https://github.com/login/oauth/access_token")
        .userInfoUri("https://api.github.com/user")
        .userNmaeAttributeName("id")
        .clientName("GitHub")
        .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
        .redirectUriTemplate("{baseUrl}/{action}/oauth2/code/{registrationId}")
        .build();