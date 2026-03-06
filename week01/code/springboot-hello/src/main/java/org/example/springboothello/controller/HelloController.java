package org.example.springboothello.controller;

import org.example.springboothello.vo.ResultVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public ResultVO<String> hello() {
        // 返回符合规格的欢迎信息
        return ResultVO.success("Hello Spring Boot");
    }
}