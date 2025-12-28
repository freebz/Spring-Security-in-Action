// 예제 20.19 WebTestClientConfigurer를 이용해 모의 사용자 정의

@SpringBootTest
@AutoConfigureWebTestClient
public class MainTests {

    @Autowired
    private WebTestClient client;

    // 생략된 코드
    
    @Test
    void testCallHelloWithValidUserWithMockUser() {
        client.mutateWith(mockUser())
            .get()
            .uri("/hello")
            .exchange()
            .expectStatus().isOk();
    }
}