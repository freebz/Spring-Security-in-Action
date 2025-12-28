// 예제 20.12 getName() 메서드에 대한 세 테스트 시나리오의 구성

@SpringBootTest
@AutoConfigureMockMvc
public class MainTests {

    @Autowired
    private NameService nameService;
    
    @Test
    void testNameServiceWithNoUser() {
        assertThrows(AuthenticationException.class, () -> nameService.getName());
    }

    @Test
    @WithMockUser(authorities = "read")
    void testNameServiceWithUserButWrongAuthority() {
        assertThrows(AccessDeniedException.class, () -> nameService.getName());
    }

    @Test
    @WithMockUser(authorities = "write")
    void testNameServiceWithUserButCorrectAuthority() {
        var result = nameService.getName();

        assertEquals("Fantastico", result);
    }
}