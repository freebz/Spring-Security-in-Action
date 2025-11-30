// 예제 3.3 getAuthorities() 메서드의 구현

public class DummyUser implements UserDetails {

    // 생략된 코드

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(() -> "READ");
    }

    // 생략된 코드 
}