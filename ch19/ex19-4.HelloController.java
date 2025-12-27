// 예제 19.4 ReactiveSecurityContextHolder를 이용한 작업

@RestController
public class HelloController {

    @GetMapping("/hello")
    public Mono<String> hello() {
        Mono<String> message =
            ReactiveSecurityContextHolder.getContext()

                .map(ctx -> ctx.getAuthentication())
                
                .map(a -> "Hello " + a.getName());
        
        return message;
    }
}