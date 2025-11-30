// 예제 3.7 User.UserBuilder 인스턴스 만들기

User.UserBuilder builder1 = User.withUsername("bill");

UserDetails u1 = builder1
                .password("12345")
                .authorities("read", "write")
                .passwordEncoder(p -> encode(p))
                .accountExpired(false)
                .disabled(true)
                .build();

User.UserBuilder builder2 = User.withUserDetails(u);

UserDetials u2 = builder2.build();