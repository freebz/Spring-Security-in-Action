// 예제 11.7 addUser() 메서드 정의

@service
@Transactional
public class UserService {

    // 생략된 코드
    
    public void addUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
    }
}