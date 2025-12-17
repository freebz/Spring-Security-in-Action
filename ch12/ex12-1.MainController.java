// 예제 12.1 컨트롤러 클래스

@Controller
public class MainController {

    @GetMapping("/")
    public String main() {
        return "main.html";
    }
}