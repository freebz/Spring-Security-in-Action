// 예제 3.2 DummyUser 클래스

public class DummyUser implements UserDetails {

    @Override
    public String getUsername() {
        return "bill";
    }

    @Override
    public String getPassword() {
        return "12345";
    }

    // 생략된 코드
    
}