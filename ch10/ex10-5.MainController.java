// 예제 10.5 MainController 클래스의 정의

@Controller
public class MainController {

    @GetMapping("/main")
    public String main() {
        return "main.html";
    }
}