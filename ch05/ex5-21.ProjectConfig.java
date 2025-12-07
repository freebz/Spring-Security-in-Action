// 예제 5.21 로그인 양식의 기본 성공 URL 설정

@Override
protected void configure(HttpSecurity http)
    throws Exception {
    http.formLogin()
        .defaultSuccessUrl("/home", true);    

    http.authorizeRequests()
        .anyRequest().authenticated();
}