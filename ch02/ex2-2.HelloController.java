// 예제 2.2 HelloController 클래스와 REST 엔드포인트

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello!";
    }
}