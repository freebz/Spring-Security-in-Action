// 예제 20.4 @WithMockUser를 이용해 인증된 모의 사용자 정의

@SpringBootTest
@AutoConfigureMockMvc
public class MainTests {

    @Autowired
    private MockMvc mvc;
    
    // 생략된 코드

    @Test
    @WithMockUser
    public void helloAuthenticated() throws Exception {
        mvc.perform(get("/hello"))
            .andExpect(content().string("Hello!"))
            .andExpect(status().isOk());
    }
}