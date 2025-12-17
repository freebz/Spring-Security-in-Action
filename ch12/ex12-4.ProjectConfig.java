// 예제 12.4 CommonOAuth2Provider 클래스 이용

ClientRegistration cr =
    CommonOAuth2Provider.GITHUB
        .getBuilder("github")
            .clientId("a7553955a0c534ec5e6b")
            .clientSecret("1795b30b42...")
            .build();