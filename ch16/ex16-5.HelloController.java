// 예제 16.5 테스트할 엔드포인트를 정의하는 컨트롤러 클래스

@RestController
public class HelloController {

    @Autowired
    private NameService nameService;
    
    @GetMapping("/secret/names/{name}")
    public List<String> names(@PathVariable String name) {
        return nameService.getSecretnames(name);
    }
}