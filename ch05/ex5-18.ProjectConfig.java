// 예제 5.18 맞춤형 AuthenticationEntryPoint 설정

@Override
protected void configure(HttpSecurity http)
    throws Exception {
    
    http.httpBasic(c -> {
        c.realmName("OTHER");
        c.authenticationEntryPoint(new CustomEntryPoint());
    });

    http.authorizeRequests()
        .anyRequest()
        .authenticated();
}