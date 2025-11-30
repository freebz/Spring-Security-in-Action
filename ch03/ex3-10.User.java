// 예제 3.10 JPA 엔티티 책임만 있는 User 클래스 구현

@Entity
public class User {

    @Id
    private Long id;
    private String username;
    private String password;
    private String authority;

    // 생략된 getter 및 setter

}