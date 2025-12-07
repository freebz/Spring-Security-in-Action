// 예제 5.6 SecurityContext 인터페이스

public interface SecurityContext extends Serializable {

    Authentication getAuthentication();
    void setAuthentication(Authentication authentication);
}