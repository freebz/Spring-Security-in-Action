// 예제 1614 PermissionEvaluator 계약의 정의

public interface PermissionEvaluator {

    boolean hasPermission(
        Authentication a,
        Object subject,
        Object permission);
    
    boolean hasPermission(
        Authentication a,
        Serializable id,
        String type,
        Object permission);
}