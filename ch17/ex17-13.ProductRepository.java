// 예제 17.13 리포지토리 인터페이스의 쿼리에 SpEL 이용

public interface ProductRepository
    extends JpaRepository<Product, Integer> {

    @Query("SELECT p FROM Product p WHERE p.name LIKE %:text% AND p.owner=?#{authentication.name}")
    List<Product> findProductByNameContains(String text);
}