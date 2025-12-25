// 예제 16.4 엔드포인트를 구현하고, 서비스를 이용하는 컨트롤러 클래스

@RestController
public class HelloController {

    @Autowired
    private NameService nameService;

    @GetMapping("/hello")
    public String hello() {
        return "Hello, " + nameService.getName();
    }
}