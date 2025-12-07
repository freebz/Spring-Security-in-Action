// 예제 5.20 home.html 페이지에 대한 컨트롤러의 작업 메서드 정의

package com.freebz.ssia.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {

    @GetMapping("/home")
    public String home() {
        return "home.html";
    }
}