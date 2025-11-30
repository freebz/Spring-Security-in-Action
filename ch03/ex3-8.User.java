// 예제 3.8 JPA User 엔티티 클래스 정의

@Entity
public class User {

    @Id
    private Long id;
    private String username;
    private String password;
    private String authority;

    // 생략된 getter 및 setter
}