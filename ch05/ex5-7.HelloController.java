// 예제 5.7 SecurityContextHolder에서 SecurityContext 얻기

@GetMapping("/hello")
public String hello() {
    SecurityContext context = SecurityContextHolder.getContext();
    Authentication a = context.getAuthentication();

    return "Hello " + a.getName() + "!";
}