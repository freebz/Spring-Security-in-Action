// 예제 6.18 ProductRepository 인터페이스의 정의

package com.freebz.ssia.repositories;

import com.freebz.ssia.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
    extends JpaRepository<Product, Integer> {
}