// 예제 16.6 보호된 메서드를 정의하는 NameService 클래스

@Service
public class NameService {

    private Map<String, List<String>> secretNames =
        Map.of(
            "natalie", List.of("Energico", "Perfecto"),
            "emma", List.of("Fantastico"));
    
    @PreAuthorize
        ("#name == authentication.principal.username")
    public List<String> getSecretnames(String name) {
        return secretNames.get(name);
    }
}