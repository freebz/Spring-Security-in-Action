// 예제 3.4 UserDetials 인터페이스의 마지막 네 메서드의 구현

public class DummyUser implements UserDetails {

    // 생략된 코드 

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    // 생략된 코드
}