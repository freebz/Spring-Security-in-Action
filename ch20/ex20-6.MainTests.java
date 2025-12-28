// 예제 20.6 RequestPostProcessor를 이용해 모의 사용자 정의

@SpringBootTest
@AutoConfigureMockMvc
public class MainTests {

    // 생략된 코드
    
    @Test
    public void helloAuthenticatedWithUser() throws Exception {
        mvc.perform(
                get("/hello").with(user("mary")))
            .andExpect(content().string("Hello!"))
            .andExpect(status().isOk());
    }
}