// 예제 7.2 UserDetails 계약의 getAuthorities() 메서드

public interface UserDetails extends Serializable {
    Collection<? extends GrantedAuthority> getAuthorities();

    // 생략된 코드
}