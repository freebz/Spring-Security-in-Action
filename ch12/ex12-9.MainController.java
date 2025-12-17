// 예제 12.9 로그인된 사용자의 세부 정보 이용

@Controller
public class MainController {

    private Logger logger =
        Logger.getLogger(MainController.class.getName());

    @GetMapping("/")
    public String main(OAuth2AuthenticationToken token) {
        logger.info(String.valueOf(token.getPrincipal()));
        return "main.html";
    }
}