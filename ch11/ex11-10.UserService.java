// 예제 11.10 OTP 검증

@service
@Transactional
public class UserService {
    // 생략된 코드

    public boolean check(Otp otpToValidate) {
        Optional<Otp> userOtp =
            otpRepository.findOtpByUsername(
                otpToValidate.getUsername());
        
        if (userOtp.isPresent()) {
            Otp otp = userOtp.get();
            if (otpToValidate.getCode().equals(otp.getCode())) {
                return true;
            }
        }

        return false;
    };

    // 생략된 코드
}