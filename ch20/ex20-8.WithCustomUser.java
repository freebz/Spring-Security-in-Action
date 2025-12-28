// 예제 20.8 @WithCustomUser 어노테이션 정의

@Retention(RetentionPolicy.RUNTIME)
public @interface WithCustomUser {

    String username();
}