// 예제 10.14 CsrfTokenRepository 계약의 구현

public class CustomCsrfTokenRepository implements CsrfTokenRepository {

    @Autowired
    private JpaTokenRepository jpaTokenRepository;

    @Override
    public CsrfToken generateToken(
        HttpServletRequest httpServletRequest) {
      // ...
    }

    @Override
    public void saveToken(
        CsrfToken csrfToken,
        HttpServletRequest httpServletRequest,
        HttpServletResponse httpServletResponse) {
      // ...
    }

    @Override
    public CsrfToken loadToken(
        HttpServletRequest httpServletRequest) {
      // ...
    }
}