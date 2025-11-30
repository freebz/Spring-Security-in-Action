// 예제 3.9 두 책임을 가진 User 클래스

@Entity
public class User implements UserDetails {

    @Id
    private Long id;
    private String username;
    private String password;
    private String authority;

    @Override
    public String getUsername() {
        return this.usernmae;
    }

    @Override
    public String getPassword() {
        return this.password;
    }

    public String getAutority() {
        return this.authority;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(() -> this.authority);
    }

    // 생략된 코드
    
}