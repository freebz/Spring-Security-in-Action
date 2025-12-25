// 예제 17.9 Product 엔티티 클래스

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String owner;

    // 생략된 getter 및 setter
}