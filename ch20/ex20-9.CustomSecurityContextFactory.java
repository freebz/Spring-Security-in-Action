// 예제 20.9 SecurityContext를 위한 팩터리의 구현

public class CustomSecurityContextFactory
    implements WithSecurityContextFactory<WithCustomUser> {

    @Override
    public SecurityContext createSecurityContext(
        WithCustomUser withCustomUser) {
        SecurityContext context =
            SecurityContextHolder.createEmptyContext();

        var a = new UsernamePasswordAuthenticationToken(
            withCustomUser.username(), null, null);
        
        context.setAuthentication(a);

        return context;
    }
}