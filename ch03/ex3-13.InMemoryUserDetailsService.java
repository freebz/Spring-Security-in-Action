// 예제 3.13 UserDetailsService 인터페이스의 구현

public class InMemoryUserDetailsService implements UserDetailsService {

    private final List<UserDetails> users;

    public InMemoryUserDetailsService(List<UserDetails> users) {
        this.users = users;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
        throws UsernameNotFoundException {

        return users.stream()
            .filter(
                u -> u.getUsername().equals(username)
            )
            .findFirst()
            .orElseThrow(
                () -> new UsernameNotFoundException("User not found")
            );
    }
}