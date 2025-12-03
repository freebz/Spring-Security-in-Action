// 예제 4.1 PasswordEncoder의 가장 단순한 구현

public class PlainTextPasswordEncoder
    implements PasswordEncoder {
    
    @Override
    public String encode(CharSequence rawPassword) {
        return rawPassword.toString();
    }

    @Override
    public boolean matches(
        CharSequence rawPassword, String encodedPassword) {
            return rawPassword.equals(encodedPassword);
    }
}