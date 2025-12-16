// 예제 11.14 UsernamePasswordAuthentication 클래스

public class UsernamePasswordAuthentication
    extends UsernamePasswordAuthenticationToken {

    public UsernamePasswordAuthentication(
        Object principal,
        Object credentials,
        Collection<? extends GrantedAuthority> authorities) {

        super(principal, credentials, authorities);
    }

    public UsernamePasswordAuthentication(
        Object principal,
        Object credentials) {

        super(principal, credentials);
    }
}