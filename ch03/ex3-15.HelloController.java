// 예제 3.15 구현을 테스트하기 위한 엔드포인트 정의

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello!";
    }
}