// 예제 11.3 Otp 엔티티

@Entity
public class Otp {

    @Id
    private String username;
    private String code;

    // 생략된 getter 및 setter
}