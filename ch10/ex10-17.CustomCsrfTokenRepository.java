// 예제 10.17 loadToken() 메서드의 구현

@Override
public CsrfToken loadToken(
    HttpServletRequest httpServletRequest) {
    
    String identifier = httpServletRequest.getHeader("X-IDENTIFIER");

    Optional<Token> existingToken =
        jpaTokenRepository
            .findTokenByIdentifier(identifier);
    
    if (existingToken.isPresent()) {
        Token token = existingToken.get();
        return new DefaultCsrfToken(
            "X-CSRF-TOKEN",
            "_csrf",
            token.getToken());
    }

    return null;
}