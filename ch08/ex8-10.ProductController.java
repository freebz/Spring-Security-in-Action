// 예제 8.10 컨트롤러 클래스에서 경로 변수가 포함된 앤드포인트의 정의

@RestController
public class ProductController {

    @GetMapping("/product/{code}")
    public String productCode(@PathVariable String code) {
        return code;
    }
}