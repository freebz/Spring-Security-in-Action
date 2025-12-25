// 예제 16.3 메서드에 사전 권한 부여를 정의하는 서비스 클래스

@Service
public class NameService {

    @PreAuthorize("hasAuthority('write')")
    public String getName() {
        return "Fantastico";
    }
}