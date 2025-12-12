// 예제 8.12 컨트롤러 클래스 내 /hello 엔드포인트 정의

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello!";
    }
}