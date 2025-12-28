// 예제20.13 httpBasic() RequestPostProcessor를 이용한 인증 테스트

@SpringBootTest
@AutoConfigureMockMvc
public class AuthenticationTests {

    @Autowired
    private MockMvc mvc;

    @Test
    public void helloAuthenticationWithValidUser() throws Exception {
        mvc.perform(
            get("/hello")
                .with(httpBasic("john","12345")))
                .andExpect(status().isOk());
    }

    @Test
    public void helloAuthenticationWithInvalidUser() throws Exception {
        mvc.perform(
            get("/hello")
                .with(httpBasic("mary","12345")))
                .andExpect(status().isUnauthorized());
    }
}