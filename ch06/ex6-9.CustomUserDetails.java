// 예제 6.9 UserDetails 인터페이스의 구현

public class CustomUserDetails implements UserDetails {

    private final User user;

    public CustomUserDetails(User user) {
        this.user = user;
    }

    // 생략된 코드
    
    public final User getUser() {
        return user;
    }
}