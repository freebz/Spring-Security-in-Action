// 예제 11.4 UserRepository 인터페이스

package com.freebz.ssia.repositories;

import com.freebz.ssia.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {

    Optional<User> findUserByUsername(String username);
}