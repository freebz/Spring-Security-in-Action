// 예제 20.2 테스트 시나리오 구현을 위한 MockMvc 추가

@SpringBootTest
@AutoConfigureMockMvc
public class MainTests {

    @Autowired
    private MockMvc mvc;
}