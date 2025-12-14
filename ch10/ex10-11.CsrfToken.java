// 예제 10.11 CsrfToken 인터페이스의 정의

public interface CsrfToken extends Serializable {

    String getHeaderName();
    String getParameterName();
    String getToken();
}