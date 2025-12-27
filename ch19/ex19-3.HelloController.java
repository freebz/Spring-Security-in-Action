// 예제 19.3 HelloController 클래스

@RestController
public class HelloController {

    @GetMapping("/hello")
    public Mono<String> hello(
        Mono<Authentication> auth) {
        
        Mono<String> message =
            auth.map(a -> "Hello " + a.getName());
        
        return message;
    }
}