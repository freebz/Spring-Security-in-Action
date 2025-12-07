// 예제 5.8 스프링이 Authentication 값을 메서드의 매개 변수에 주입

@GetMapping("/hello")
public String hello(Authentication a) {
    return "Hello " + a.getName() + "!";
}