// 예제 16.15 권한 부여 규칙의 구현

@Component
public class DocumentsPermissionEvaluator
    implements PermissionEvaluator {

    @Override
    public boolean hasPermission(
        Authentication authentication,
        Object target,
        Object permission) {

        Document document = (Document) target;
        String p = (String) permission;

        boolean admin =
            authentication.getAuthorities()
                .stream()
                .anyMatch(a -> a.getAuthority().equals(p));
        
        return admin ||
            document.getOwner()
                .equals(authentication.getName());
    }

    @Override
    public boolean hasPermission(Authentication authentication,
                                 Serializable targetId,
                                 String targetType,
                                 Object permission) {
        return false;
    }
}