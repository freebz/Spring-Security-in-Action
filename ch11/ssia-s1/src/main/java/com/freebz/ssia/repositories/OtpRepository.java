// 예제 11.5 OtpRepository 인터페이스

package com.freebz.ssia.repositories;

import com.freebz.ssia.entities.Otp;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OtpRepository extends JpaRepository<Otp, String> {

    Optional<Otp> findOtpByUsername(String username);
}