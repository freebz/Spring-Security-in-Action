// 예제 11.4 UserRepository 인터페이스

public interface UserRepository extends JpaRepository<User, String> {

    Optional<User> findUserByUsername(String username);
}