// 예제 17.7 ProductService 클래스


@Service
public class ProductService {

    @PostFilter("filterObject.owner == authentication.name")
    public List<Product> sellProducts() {
        List<Product> products = new ArrayList<>();

        products.add(new Product("beer", "nikolai"));
        products.add(new Product("candy", "nikolai"));
        products.add(new Product("chocolate", "julien"));

        return products;
    }
}