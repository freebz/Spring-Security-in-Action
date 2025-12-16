// 예제 11.5 OtpRepository 인터페이스

public interface OtpRepository extends JpaRepository<Otp, String> {

    Optional<Otp> findOtpByUsername(String username);
}