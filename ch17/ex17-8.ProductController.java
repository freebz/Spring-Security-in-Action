// 예제 17.8 ProductController 클래스

@RestController
public class ProductController {

    @Autowired
    private ProductService productService;
    
    @GetMapping("/find")
    public List<Product> findProducts() {
        return productService.findProducts();
    }
}