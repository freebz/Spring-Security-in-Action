// 예제 11.13 TestController 클래스

@RestController
public class TestController {

    @GetMapping("/test")
    public String test() {
        return "Test";
    }
}