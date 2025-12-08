// 예제 6.14 인증 논리에 이용되는 checkPassword() 메서드

private Authentication checkPassword(CustomUserDetails user,
                                    String rawPassword,
                                    PasswordEncoder encoder) {
    if (encoder.matches(rawPassword, user.getPassword())) {
        return new UsernamePasswordAuthenticationToken(
                        user.getUsername(),
                        user.getPassword(),
                        user.getAuthorities());
    } else {
        throw new BadCredentialsException("Bad credentials");
    }
}