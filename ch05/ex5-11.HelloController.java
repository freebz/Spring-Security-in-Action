// 예제 5.11 Callable 객체를 정의하고 별도의 스레드에서 작업 실행

@GetMapping("/ciao")
public String ciao() throws Exception {
    Callable<String> task = () -> {
        SecurityContext context = SecurityContextHolder.getContext();
        return context.getAuthentication().getName();
    };

    ...
}