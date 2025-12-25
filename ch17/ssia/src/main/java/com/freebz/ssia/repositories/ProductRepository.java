// 예제 17.13 리포지토리 인터페이스의 쿼리에 SpEL 이용

package com.freebz.ssia.repositories;

import com.freebz.ssia.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.security.access.prepost.PostFilter;

import java.util.List;

public interface ProductRepository
    extends JpaRepository<Product, Integer> {

    // @PostFilter("filterObject.owner == authentication.name")
    @Query("SELECT p FROM Product p WHERE p.name LIKE %:text% AND p.owner=?#{authentication.name}")
    List<Product> findProductByNameContains(String text);
}