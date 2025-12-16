// 예제 11.8 첫 번째 인증 단계 구현

@service
@Transactional
public class UserService {

    // 생략된 코드

    public void auth(User user) {
        Optional<User> o =
            userRepository.findUserByUsername(user.getUsername());
        
        if(o.isPresent()) {
            User u = o.get();
            if (passwordEncoder.matches(
                    user.getPassword(),
                    u.getPassword())) {
                renewOtp(u);
            } else {
                throw new BadCredentialsException
                    ("Bad credentials.");
            }
        } else {
            throw new BadCredentialsException
                ("Bad credentials.");
        }
    }

    private void renewOtp(User u) {
        String code = GenerateCodeUtil
            .generateCode();
        
        Optional<Otp> userOtp =
            otpRepository.findOtpByUsername(u.getUsername());
        
        if (userOtp.isPresent()) {
            Otp otp = userOtp.get();
            otp.setCode(code);
        } else {
            Otp otp = new Otp();
            otp.setUsername(u.getUsername());
            otp.setCode(code);
            otpRepository.save(otp);
        }
    }

    // 생략된 코드
}