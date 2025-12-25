// 예제 17.11 ProductController 클래스

@RestController
public class ProductController {

    @Autowired
    private ProductRepository productRepository;
    
    @GetMapping("/products/{text}")
    public List<Product> findProductsContaining(@PathVariable String text) {

        return productRepository.findProductByNameContains(text);
    }
}