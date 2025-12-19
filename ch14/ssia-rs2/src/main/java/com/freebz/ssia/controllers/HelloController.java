// 예제 14.1 테스트 엔드포인트를 정의하는 컨트롤러 클래스

package com.freebz.ssia.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello";
    }
}