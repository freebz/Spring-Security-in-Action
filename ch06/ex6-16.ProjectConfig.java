// 예제 6.16 formLogin을 인증 메서드로 구성

@Override
protected void configure(HttpSecurity http)
    throws Exception {
    
    http.formLogin()
        .defaultSuccessUrl("/main", true);
    
    http.authorizeRequests()
        .anyRequest().authenticated();
}