// 예제 3.6 User 빌더 클래스로 사용자 구성

UserDetails u = User.withUsername("bill")
                .password("12345")
                .authorities("read", "write")
                .accountExpired(false)
                .disabled(true)
                .build();