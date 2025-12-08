// 예제 6.13 authenticate()를 재정의해 인증 논리 정의

@Override
public Authentication authenticate(Authentication authentication)
        throws AuthenticationException {
    
    String username = authentication.getName();
    String password = authentication
            .getCredentials()
            .toString();
    
    CustomUserDetails user =
        userDetailsService.loadUserByUsername(username);
    
    switch (user.getUser().getAlgorithm()) {
        case BCRYPT:
            return checkPassword(user, password, bCryptPasswordEncoder);
        case SCRYPT:
            return checkPassword(user, password, sCryptPasswordEncoder);
    }

    throw new BadCredentialsException("Bad credentials");
}