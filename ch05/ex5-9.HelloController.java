// 예제 5.9 다른 스레드로 실행되는 @Async 메서드

@GetMapping("/bye")
@Async
public void goodBye() {
    SecurityContext context = SecurityContextHolder.getContext();
    String username = context.getAuthentication().getName();

    // 사용자 이름으로 작업 수행
}