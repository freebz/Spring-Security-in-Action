// 예제 8.3 애플리케이션에 /hola 경로에 대한 새 엔드포인트 추가

@RestController
public class HelloController {

    // 생략된 코드
    
    @GetMapping("/hola")
    public String hola() {
        return "Hola!";
    }
}