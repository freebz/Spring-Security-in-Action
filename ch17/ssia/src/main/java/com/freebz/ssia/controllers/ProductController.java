// 예제 17.11 ProductController 클래스

package com.freebz.ssia.controllers;

import com.freebz.ssia.model.Product;
// import com.freebz.ssia.entities.Product;
import com.freebz.ssia.service.ProductService;
import com.freebz.ssia.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/sell")
    public List<Product> sellProduct() {
        List<Product> products = List.of(
            new Product("beer", "nikolai"),
            new Product("candy", "nikolai"),
            new Product("chocolate", "julien"));
        return productService.sellProducts(products);
    }

    @GetMapping("/find")
    public List<Product> findProducts() {
        return productService.findProducts();
    }

    @GetMapping("/products/{text}")
    public List<com.freebz.ssia.entities.Product> findProductsContaining(@PathVariable String text) {

        return productRepository.findProductByNameContains(text);
    }
}