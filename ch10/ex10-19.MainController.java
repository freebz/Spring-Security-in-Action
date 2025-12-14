// 예제 10.19 컨트롤러 클래스의 정의

@Controller
public class MainController {

    private Logger logger =
        Logger.getLogger(MainController.class.getName());
    
    @GetMapping("/")
    public String main() {
        return "main.html";
    }

    @PostMapping("/test")
    @ResponseBody
    public String test() {
        logger.info("Test method called");
        return "HELLO";
    }
}