// 예제 10.12 JPA 엔티티 클래스의 정의

@Entity
public class Token {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String identifier;
    private String token;

    // 생략된 코드
}