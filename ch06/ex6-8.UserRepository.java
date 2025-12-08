// 예제 6.8 User 엔티티에 대한 스프링 데이터 리포지토리 정의

public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findUserByUsername(String u);
}