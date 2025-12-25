// 예제 16.9 권한 부여된 메서드를 정의하는 BookService 클래스

@Service
public class BookService {

    private Map<String, Employee> records =
        Map.of("emma",
            new Employee("Emma Thompson",
                List.of("Karamazov Brothers"),
                List.of("accountant", "reader")),
            "natalie",
            new Employee("Natalie Parker",
                List.of("Beautiful Paris"),
                List.of("resercher"))
        );
    
    @PostAuthorize("returnObject.roles.contains('reader')")
    public Employee getBookDetails(String name) {
        return records.get(name);
    }
}