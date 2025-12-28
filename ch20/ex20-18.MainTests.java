// 예제 20.18 @WithMockUser로 리액티브 구현 테스트

@SpringBootTest
@AutoConfigureWebTestClient
public class MainTests {

    @Autowired
    private WebTestClient client;

    @Test
    @WithMockUser
    void testCallHellowWithValidUser() {
        client.get()
            .uri("/hello")
            .exchange()
            .expectStatus().isOk();
    }
}