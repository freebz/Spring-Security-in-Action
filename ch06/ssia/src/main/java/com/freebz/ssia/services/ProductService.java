// 예제 6.19 ProductService 클래스의 구현

package com.freebz.ssia.services;

import com.freebz.ssia.entities.Product;
import com.freebz.ssia.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> findAll() {
        return productRepository.findAll();
    }
}