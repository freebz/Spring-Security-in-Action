// 예제 10.13 JpaTokenRepository 인터페이스의 정의

package com.freebz.ssia.repositories;

import com.freebz.ssia.entities.Token;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaTokenRepository
    extends JpaRepository<Token, Integer> {

    Optional<Token> findTokenByIdentifier(String identifier);
}