// 예제 17.3 ProductService 클래스에서 @PreFilter 어노테이션 이용

@Service
public class ProductService {

    @PreFilter("filterObject.owner == authentication.name")
    public List<Product> sellProducts(List<Product> products) {
        // 상품을 판매하고 판매된 상품 목록을 반환
        return products;
    }
}