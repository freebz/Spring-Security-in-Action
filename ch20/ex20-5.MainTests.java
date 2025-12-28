// 예제 20.5 모의 사용자의 세부 정보 구성

@SpringBootTest
@AutoConfigureMockMvc
public class MainTests {

    // 생략된 코드

    @Test @WithMockUser(username= "mary")
    public void helloAuthenticated() throws Exception {
        mvc.perform(get("/hello"))
            .andExpect(content().string("Hello, mary!"))
            .andExpect(status().isOk());
    }
}