// 예제 10.13 JpaTokenRepository 인터페이스의 정의

public interface JpaTokenRepository
    extends JpaRepository<Token, Integer> {

    Optional<Token> findTokenByIdentifier(String identifier);
}