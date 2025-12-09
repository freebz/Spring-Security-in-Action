// 예제 7.1 GrantedAuthority 계약

public interface GrantedAuthority extends Serializable {
    String getAuthority();
}